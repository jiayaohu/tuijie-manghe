<?php


namespace App\Http\Controllers\Api;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\DB;
use App\Rules\Phone;
use App\Rules\Cardid;
use App\Logic\CaptchaLogic;
use App\Logic\WechatLogic;
use App\Logic\UserLogic;
use Obs\ObsClient;
use function Illuminate\Events\queueable;

class UserController extends Controller{



    /**
     * 微信小程序登录
     * @param Request $request
     * @return \Illuminate\Http\JsonResponse
     * @throws CommonException
     * @throws ParamException
     * @throws \EasyWeChat\Kernel\Exceptions\InvalidConfigException
     */
    public function login(Request $request) {

        $code = $request->get('code');

        if (empty($code)) {

            return  $this->failed(-1,'code不能为空');
        }
        $response = (new WechatLogic())->mpLogin($code);
        return $this->success($response);
    }

    //小程序绑定手机号
    public function bindMobile(Request $request) {
        $data = $this->validate($request, [
            'data' => ['required'],
            'iv' => ['required'],
            'session_key'=>['required']
        ]);

        $phone = UserLogic::bindMobile($data);
        // print_r($a);die;
        return $this->success(['phone' => $phone]);
    }

    //获取手机号和用户信息保存
    public function wxLogins(Request $request){
        $params = $this->validate($request, [
            'phone' => ['required',new Phone]
        ]);

        if(!$request->smscode && !$request->openid){
            return  $this->failed(-1,'请选择一项登录方式');
        }

        if($request->smscode){
            $ress = CaptchaLogic::verifySmsCode(CaptchaLogic::SCENE_REGISTER,$params['phone'],$request->smscode);
            if(!$ress){
                $this->failed(-1,'验证码错误');
            }
        }
        if($request->openid){
            $params['openid'] = $request->openid;
        }

        if($request->unionid){
            $params['unionid'] = $request->unionid;
        }

        $params['api_token'] = $this->getNonceStr();

        //判断是否存在改手机号记录
        if(Db::table('users')->where('phone',$params['phone'])->exists()){
            $params['updated_at'] = date('Y-m-d H:i:s');
            Db::table('users')->where('phone',$params['phone'])->update($params);
        }else{
            DB::beginTransaction();
            try {
                $params['created_at'] = date('Y-m-d H:i:s');
                $params['type'] = 1;
                $id = DB::table('users')->insertGetId($params);
                DB::commit();
                return $this->success(['api_token'=>$params['api_token']]);
            }catch(\Exception $e){
                DB::rollBack();
                return $this->failed(-6,'登录失败');
            }
        }
        return $this->success(['api_token'=>$params['api_token']]);
    }

    //短信
    public function guest(Request $request) {
        // echo 11;die;
        $params = $this->validate($request, [
            'phone' => ['required',new Phone]
        ]);
        //$mobile = $params['phone'];
        // echo 11;die;
        $res = CaptchaLogic::genSmsCode( $params['phone'], 180);
        //print_r($res);die;
        if (!$res) {
            throw new CommonException("发送失败，请稍后再试");
        } else {
            return $this->success();
        }
    }

    //注销
    public function logout(Request $request) {

        DB::table('users')->where(['id'=>$this->user()->id])->update(['status'=>2]);
        return $this->success();
    }

    //填写邀请码
    public function add_my_code(Request $request) {

        $params = $this->validate($request, [
            'my_code' => ['required']
        ]);
        $user = DB::table('users')->where('my_code',$params['my_code'])->first();
        if(!isset($user->id)){
            return $this->failed(-1,'账号不存在');
        }
        DB::table('users')->where(['id'=>$this->user()->id])->update(['pid'=>$params['my_code']]);
        return $this->success();
    }

    /**
  * 产生随机字符串，不长于32位
  * @param int $length
  * @return string 产生的随机字符串
  */
    public function getNonceStr($length = 32)
    {
        $chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        $str = '';
        for ($i = 0; $i < $length; $i++) {
            $str .= substr($chars, mt_rand(0, strlen($chars) - 1), 1);
        }
        return $str;
    }



    //修改个人信息或者切换身份
    public function updateuser(Request $request){

        if($request->login_type){
            if($this->user()->type == 2){
                $params['login_type'] = $request->login_type;
            }else{
                return $this->failed(-1,'身份为普通用户,不允许切换身份');
            }
        }else{

            $type = $this->validate($request,[
                'type' => ['required']
            ]);

            //陪诊师入驻
            if($type['type'] == 2){
                $params = $this->validate($request, [
                    'name'=>['required'],
                    'sex'=>['required'],
                    'card_id'=>['required',new Cardid],
                    'service_type'=>['required'],
                    'card_zm'=>['required'],
                    'card_fm'=>['required'],
                    'sh_img'=>['required'],
                    'type'=>['']
                ]);
                //print_r($params);die;
                if(is_array($params['sh_img'])){
                    $params['sh_img'] = json_encode($params['sh_img']);
                }
            }else{
                //修改个人信息
                $params = $this->validate($request, [
                    'avatar' => ['required'],
                    'name'=>['required'],
                    'nickname'=>[''],
                ]);
            }
        }

        //print_r($params);die;
        $res = DB::table('users')->where(['id'=>$this->user()->id])->update($params);
        //print_r($res);die;
        if($res){
            return $this->success();
        }else{
            return $this->failed();
        }
    }


    //个人信息
    public function detailuser(Request $request){

        $visit = DB::table('visit')->where('user_id',$this->user()->id)->count();
        $companion = DB::table('user_store_up')->where('user_id',$this->user()->id)->count();
        $data = [
            'id'=>$this->user()->id,
            'name'=>$this->user()->name?$this->user()->name:$this->user()->nickname,
            'nickname'=>$this->user()->nickname,
            'avatar'=>$this->user()->avatar,
            'phone'=>$this->user()->phone,
            'card_id'=>$this->user()->card_id,
            'card_zm'=>$this->user()->card_zm,
            'card_fm'=>$this->user()->card_fm,
            'service_type'=>$this->user()->service_type?json_decode($this->user()->service_type,true):[],
            'sh_img'=>$this->user()->sh_img,
            'type'=>$this->user()->type,
            'login_type'=>$this->user()->login_type,
            'rz_type'=>$this->user()->type!=1?$this->user()->rz_type:0,
            'is_status'=>$this->user()->is_status,
            'visit_count'=>$visit,
            'companion_count'=>$companion
        ];

        if($this->user()->openid){
            $data['wx_status'] = 1;
        }else{
            $data['wx_status'] = 2;
        }
        return $this->success($data);
    }

    //上传视频或图片
    // public function upload(Request $request) {
    //     $urls = [];
    //     foreach ($request->file() as $file) {
    //         $urls[] = $file->store('images/' . date('Ymd'), 'public');
    //     }
    //     return $this->success($urls);
    // }

//    public function upload(Request $request) {
//        $urls = [];
//        foreach ($request->file() as $file) {
//            //获取上传图片的临时地址
//            $tmppath = $file->getRealPath();
//            //生成文件名
//            $fileName = rand(1000,9999) . $file->getFilename() . time() .date('ymd') . '.' . $file->getClientOriginalExtension();
//            //拼接上传的文件夹路径(按照日期格式1810/17/xxxx.jpg)
//            $pathName = 'images/'.$fileName;
//            //上传图片到阿里云OSS
//            OSS::publicUpload(env('OSS_BUCKET'), $pathName, $tmppath, ['ContentType' => $file->getClientMimeType()]);
//
//            //获取上传图片的Url链接
//            //$urls[] = OSS::getPublicObjectURL('zhuyitong-20230309', $pathName);
//            $urls[] = $pathName;
//        }
//        return $this->success($urls);
//    }


    public function upload(Request $request) {
        //dd($request->file());
        // 创建ObsClient实例
        $obsClient = new ObsClient([
            'key' => env('OBS_ACCESS_ID'),
            'secret' => env('OBS_ACCESS_KEY'),
            'endpoint' => env('OBS_ENDPOINT'),
        ]);
        //print_r($obsClient);die;
        // 使用访问OBS
        $urls = [];
        foreach ($request->file() as $file) {

            //获取上传图片的临时地址
            $tmppath = $file->getRealPath();
            //dd($tmppath);
            //生成文件名
            $fileName = rand(1000,9999) . $file->getFilename() . time() .date('ymd') . '.' . $file->getClientOriginalExtension();
            //拼接上传的文件夹路径(按照日期格式1810/17/xxxx.jpg)
            $pathName = 'images/'.$fileName;
            //上传图片到华为云OBS
            $resp = $obsClient->putObject([
                'Bucket' => env("OBS_BUCKET"),
                'Key' => 'images/'.$fileName,
                'SourceFile' => $tmppath,
            ]);
            //dd($resp);
            //获取上传图片的Url链接
            //$urls[] = OSS::getPublicObjectURL('zhuyitong-20230309', $pathName);
            $urls[] = $pathName;
        }
        //关闭obsClient
        $obsClient -> close();
        return $this->success($urls);
    }

    //选择就诊人
    public function visit(Request $request){
        $user_id = $this->user()->id;
        $visit = DB::table('visit')->select('id','name','status','sex','age','card_id')->where('user_id',$user_id)->get();
        return $this->success($visit);

    }

    //添加就诊人
    public function addvisit(Request $request){

            $params = $this->validate($request, [
                'name'=>['required'],
                'phone'=>['required',new Phone],
                'age'=>['required'],
                'sex'=>['required'],
                'status'=>['required'],
                'card_id'=>['required',new Cardid],
                'is_age'=>['required'],
                'relation'=>[''],
            ]);
            //print_r($params);die;
            if($params['is_age'] == 1){
                if($params['age'] < 18){
                    return $this->failed(-1,'年龄不能小于18岁');
                }

            }else{
                if($params['age'] >= 18){
                    return $this->failed(-1,'年龄不能大于18岁');
                }
            }
            $params['user_id'] = $this->user()->id;
            $params['created_at'] = date('Y-m-d H:i:s');
            $params['updated_at'] = date('Y-m-d H:i:s');
        DB::beginTransaction();
        try{

            $id = DB::table('visit')->insertGetId($params);
            if($params['status'] == 1){

                DB::table('visit')->where([['id','!=',$id],['user_id',$params['user_id']]])->update(['status'=>2]);
            }
            DB::commit();
            return $this->success($id);
        }catch(\Exception $e){
            DB::rollBack();
            return $this->failed(-2,'添加失败');
        }
    }

    //就诊人详情
    public function detailvisit(Request $request){
        $params = $this->validate($request, [
            'id' => ['required'],
        ]);
        $params['user_id'] = $this->user()->id;
        $visit = DB::table('visit')->where($params)->first();
        return $this->success($visit);

    }
    //修改就诊人
    public function editvisit(Request $request){
        DB::beginTransaction();
        try{

            $params = $this->validate($request,[
                'id'=>['required'],
                'name'=>['required'],
                'phone'=>['required',new Phone],
                'age'=>['required'],
                'sex'=>['required'],
                'status'=>['required'],
                'card_id'=>['required',new Cardid],
                'is_age'=>['required'],
                'relation'=>[''],
            ]);

            if($params['is_age'] == 1){
                if($params['age'] < 18){
                    return $this->failed(-1,'年龄不能小于18岁');
                }

            }else{
                if($params['age'] >= 18){
                    return $this->failed(-1,'年龄不能大于18岁');
                }
            }
            $params['updated_at'] = date('Y-m-d H:i:s');

            DB::table('visit')->where('id',$params['id'])->update($params);

            if($params['status'] == 1){

                DB::table('visit')->where([['id','!=',$params['id']],['user_id',$this->user()->id]])->update(['status'=>2]);
            }
            return $this->success();
            DB::commit();
            return $this->success($id);
        }catch(\Exception $e){
            DB::rollBack();
            return $this->failed(-2,'修改失败');
        }
    }
    //删除就诊人
    public function delvisit(Request $request){

        DB::beginTransaction();
        try{
            $params = $this->validate($request,[
                'id'=>['required']
            ]);

            DB::table('visit')->where([['user_id',$this->user()->id],['id',$params['id']]])->delete();
            DB::commit();
            return $this->success();
        }catch(\Exception $e){
            DB::rollBack();
            return $this->failed(-2,'删除失败');
        }
    }



    //陪诊师列表
    public function companion(Request $request,$page=0){

        $limit=10;
        if ($request->page) {
            $page = $request->page;
        }
        $offset = $limit*$page;

        $where[] = ['status',1];
        $where[] = ['type',2];
        $where[] = ['is_status',1];
        if($request->name){
            $where[] = ['name','like','%'.$request->name.'%'];
        }

        if($request->service_type){
            $users = DB::table('users')
            ->select('id','name','avatar','status','star','rz_type','description','store_up_num','evaluate_num')
            ->where($where)
            ->whereJsonContains('service_type',(string)$request->service_type)
            ->limit($limit)
            ->offset($offset)
            ->orderBy('star','desc')
            ->get();
        }else{
            $users = DB::table('users')
            ->select('id','name','avatar','status','star','rz_type','description','store_up_num','evaluate_num')
            ->where($where)
            ->limit($limit)
            ->offset($offset)
            ->orderBy('star','desc')
            ->get();

        }

        return $this->success($users);

    }

    //陪诊师详情
    public function detailcompanion(Request $request){
        $params = $this->validate($request, [
            'id' => ['required'],
        ]);
        $user= DB::table('users')->select('id','name','avatar','status','star','rz_type','description','store_up_num','evaluate_num')->find($params['id']);
        if($user->store_up_num){
            if(DB::table('user_store_up')->where([['user_id',$this->user()->id],['companion_id',$user->id]])->exists()){
                $user->is_store_up = 1;
            }
        }else{
            $user->is_store_up = 0;
        }
        return $this->success($user);
    }

    //陪诊师评价
    public function companion_evaluate(Request $request,$page=0){
        $params = $this->validate($request, [
            'id' => ['required'],
        ]);

        $limit = 2;
        //echo $page;die;
        if ($request->page) {
            $page = $request->page;
        }
        $offset = $page*$limit;
        $evaluate = DB::table('evaluate as a')
        ->select('a.title','a.thumb','a.created_at','b.name','b.avatar','b.star','c.type')
        ->leftJoin('users as b','a.user_id','=','b.id')
        ->leftJoin('order as c','a.order_id','=','c.id')
        ->where('a.evaluate_id',$params['id'])
        ->limit($limit)
        ->offset($offset)
        ->get();
        //print_r($evaluate);die;
        foreach ($evaluate as $key => &$value) {

            if($value->thumb){
                $thumb = json_decode($value->thumb,true);
                foreach ($thumb as $key1 => &$value1) {
                    $value1 = env('OSS_URL').$value1;
                }
                $value->thumb = $thumb;
            }

            $value->avatar = $value->avatar?env('OSS_URL').$value->avatar:'';
            $type = DB::table('service')->find($value->type);
            $value->type = $type->name;
        }
        return $this->success($evaluate);
    }

    //收藏
    public function store_up(Request $request)
    {

        $params = $this->validate($request,[
                'id'=>['required']
            ]);

        $data = DB::table('user_store_up')->where([['user_id',$this->user()->id],['companion_id',$params['id']]])->first();
        if($data){
            return $this->failed(-2,'已收藏');
        }

        DB::beginTransaction();

        try{

            $insert = DB::table('user_store_up')->insertGetId(['user_id'=>$this->user()->id,'companion_id'=>$params['id']]);
            DB::table('users')->where('id',$params['id'])->increment('store_up_num');
            DB::commit();
            return $this->success($insert);
        }catch(\Exception $e){
            DB::rollBack();
            return $this->failed(-3,'关注失败');
        }

    }

    //我的收藏列表
    public function my_store_up(Request $request,$page =0)
    {
        $uid = $this->user()->id;
        //$uid = 3;

        $limit = 10;
        //echo $page;die;
        if ($request->page) {
            $page = $request->page;
        }

        $offset = $page*$limit;

        if($request->service_type){

            $list =  DB::table('user_store_up as a')
            ->select('a.id','a.companion_id','b.name','b.avatar','b.star','b.rz_type','b.description','b.store_up_num','b.evaluate_num')
            ->leftJoin('users as b', 'b.id', '=', 'a.companion_id')
            ->where([['a.user_id',$uid],['b.status',1]])
            ->whereJsonContains('b.service_type',(string)$request->service_type)
            ->limit($limit)
            ->offset($offset)
            ->orderBy('a.id','desc')->get();
        }else{

            $list =  DB::table('user_store_up as a')
            ->select('a.id','a.companion_id','b.name','b.avatar','b.star','b.rz_type','b.description','b.store_up_num','b.evaluate_num')
            ->leftJoin('users as b', 'b.id', '=', 'a.companion_id')
            ->where([['a.user_id',$uid],['b.status',1]])
            ->limit($limit)
            ->offset($offset)
            ->orderBy('a.id','desc')->get();
        }

        return $this->success($list);
    }

    //删除我的收藏列表
    public function del_my_store(Request $request)
    {
        $params = $this->validate($request,[
            'companion_id'=>['required']
        ]);
        $uid = $this->user()->id;
        DB::beginTransaction();

        try{

            $data =  DB::table('user_store_up')->where([['companion_id',$params['companion_id']],['user_id',$uid]])->delete();
            DB::table('users')->where('id',$params['companion_id'])->decrement('store_up_num');
            DB::commit();
            return $this->success();
        }catch(\Exception $e){
            DB::rollBack();
            return $this->failed(-1,'取关失败');
        }

        return $this->success($data);
    }

    //消息列表
    public function notice(Request $request,$page=0){

        $limit=8;
        if ($request->page) {
            $page = $request->page;
        }

        $offset = $limit*$page;
        $notice = DB::table('notice')
        ->where('user_id',$this->user()->id)
        ->orwhere('type',0)
        ->limit($limit)
        ->offset($offset)
        ->orderBy('id','desc')
        ->get();
        foreach ($notice as $key => &$value) {
            $value->type = $value->type == 1?'订单消息':($value->type==2?'分配消息':($value->type==3?'审核消息':'系统消息'));
        }
        return $this->success($notice);

    }


    //邀请中心
    public function invite(Request $request){


        if(!$this->user()->my_code){
            $my_code = $this->createCode($this->user()->id);
            DB::table('users')->where('id',$this->user()->id)->update(['my_code'=>$my_code]);
            return $this->success(['my_code'=>$my_code,'user'=>[]]);
        }else{

            $user = DB::table('users')->select('name','avatar','created_at')->where('pid',$this->user()->my_code)->get();

            return $this->success(['my_code'=>$this->user()->my_code,'user'=>$user]);
        }
    }

    //生成唯一邀请码
    function createCode($userId)
    {
        $code = 'abcdefghijklmnopqrstuvwxyz';
        $rand = $code[rand(0, 25)]
            . strtoupper(dechex(date('m')))
            . date('d') . substr(time(), -5)
            . substr(microtime(), 2, 5)
            . sprintf('%02d', rand(0, 99));
        for (
            $a = md5($rand, true),
            $s = '0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIGKLMNOPQRSTUVWSYZ',
            $d = '',
            $f = 0;
            $f < 6;
            $g = ord($a[$f]),
            $d .= $s[($g ^ ord($a[$f + 8])) - $g & 0x1F],
            $f++
        ) ;
        return 'ZYT_'.$d;
    }

}
