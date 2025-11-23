<?php


namespace App\Http\Controllers\Api;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\DB;
use App\Http\Controllers\Api\WechatController;
class OrderController extends Controller{

   //订单列表
   public function orderlist(Request $request,$page=0){

        $limit=10;
        if ($request->page) {
            $page = $request->page;
        }
        $offset = $limit*$page;

        if($request->ordernum){
            $where[] = ['ordernum',$request->ordernum];
        }
        //print_r($this->user());die;
        if($this->user()->login_type == 1){
                //待支付
            if($request->status == 2){
                $where[] = ['status',2];
                $where[] = ['pay_status',0];
            }

            //进行中(包括预约成功和正在选择陪诊人的)
            if($request->status == 4){
                //$where[] = ['status',3];
                $where[] = ['status','>',2];
                $where[] = ['status','<',5];
            }

            //已完成
            if($request->status == 6){
                $where[] = ['status',6];
            }
            //已取消
            if($request->status == 5){
                $where[] = ['status',5];
            }

            $where[] = ['user_id',$this->user()->id];
            //print_r($where);die;
            $order = DB::table('order')
                    ->select('id','hospital','type','companion','visit','accompany_start_time','accompany_end_time','status','created_at')
                    ->where($where)
                    ->limit($limit)
                    ->offset($offset)
                    ->get();
            foreach ($order as $key => &$value) {

                $order->accompany_time = $value->accompany_start_time.' ~ '.$value->accompany_end_time;
                if($value->status == 2 && (time() - strtotime($value->created_at))/60 >15 ){

                    DB::table('order')->where([['id',$value->id],['user_id',$this->user()->id]])->update(['status'=>5]);
                    $value->status =5;
                }

                if($value->status == 4 && ($value->accompany_end_time < date('Y-m-d H:i'))){
                    DB::table('order')->where('id',$value->id)->update(['status'=>6]);
                    $data = [
                        'type'=>1,
                        'title'=>'您预约的订单号为:'.$value->ordernum."的订单已完成",
                        'user_id'=>$value->user_id,
                        'order_id'=>$value->id,
                        'created_at'=>date('Y-m-d H:i:s'),
                        'updated_at'=>date('Y-m-d H:i:s'),
                    ];
                    DB::table('notice')->insertGetId($data);
                    $value->status = 6;
                }

                $service = DB::table('service')->find($value->type);
                $value->type = $service->name;
            }
        }

        if($this->user()->login_type == 2){


            $where[] = ['companion_id',$this->user()->id];
            $where[] = ['is_order','!=',2];
            $orwhere = [];

            //如果$request->status == 7 是待接单
            if($request->status == 7){
                $where[] = ['status',3];
            }

            //如果$request->status == 8 是待服务
            if($request->status == 8){
                $where[] = ['is_order',1];
                $where[] = ['status',4];
            }

            //如果$request->status == 6 是已完成
            if($request->status == 6){
               $where[] = ['status',6];
            }

            $order = DB::table('order')
                    ->select('id','hospital','type','companion','visit','accompany_start_time','accompany_end_time','status','is_order','created_at','companion_time','ordernum','user_id')
                    ->where($where)
                    ->limit($limit)
                    ->offset($offset)
                    ->get();
            // print_r($order[0]);die;
            foreach ($order as $key => &$value) {

                if($value->is_order == 0 && isset($value->companion_time) && (time() - strtotime($value->companion_time))/60 >15 ){
                    DB::table('order')->where([['id',$value->id],['companion_id',$this->user()->id]])->update(['is_order'=>2]);
                    $data = [
                        'type'=>1,
                        'title'=>'您预约的订单号为:'.$value->ordernum."的订单预约已超时,请等待后台从新分配",
                        'user_id'=>$value->user_id,
                        'order_id'=>$value->id,
                        'created_at'=>date('Y-m-d H:i:s'),
                        'updated_at'=>date('Y-m-d H:i:s'),
                    ];
                    DB::table('notice')->insertGetId($data);
                    $value->is_order =2;
                    unset($order[$key]);
                }

                if($value->status == 4 && ($value->accompany_end_time < date('Y-m-d H:i'))){
                    DB::table('order')->where('id',$value->id)->update(['status'=>6]);
                    $data = [
                        'type'=>1,
                        'title'=>'您预约的订单号为:'.$value->ordernum."的订单已完成",
                        'user_id'=>$value->user_id,
                        'order_id'=>$value->id,
                        'created_at'=>date('Y-m-d H:i:s'),
                        'updated_at'=>date('Y-m-d H:i:s'),
                    ];
                    DB::table('notice')->insertGetId($data);
                    $value->status = 6;
                }
                $order->accompany_time = $value->accompany_start_time.' ~ '.$value->accompany_end_time;
                $service = DB::table('service')->find($value->type);
                $value->type = $service->name;

            }

        }


        return $this->success($order);

   }

   //接单  转让
   public function isorder(Request $request){

        $params = $this->validate($request, [
            'id'=>['required'],
            'is_order'=>['required'],
        ]);

        $order = DB::table('order')->find($params['id']);
        DB::beginTransaction();
        try{


            if($params['is_order'] == 1){
                $params['status'] = 4;
                $data = [
                    'type'=>1,
                    'title'=>'您预约的订单号为:'.$order->ordernum."的订单预约已成功,请等待服务。",
                    'user_id'=>$order->user_id,
                    'order_id'=>$params['id'],
                    'created_at'=>date('Y-m-d H:i:s'),
                    'updated_at'=>date('Y-m-d H:i:s'),
                ];
                DB::table('notice')->insertGetId($data);
            }
            DB::table('order')->where([['id',$params['id']],['companion_id',$this->user()->id]])->update($params);
            DB::commit();
            return $this->success();
        }catch(\Exception $e){
            DB::rollBack();
            return $this->failed(-2,'添加失败');
        }
   }

   //上传凭证
   public function thumb_cases(Request $request){
        $params = $this->validate($request, [
            'id'=>['required'],
            'thumb_cases'=>[],
        ]);
        $params['thumb_cases_time'] = date('Y-m-d H:i:s');
        $update = DB::table('order')->where([['id',$params['id']],['companion_id',$this->user()->id]])->update($params);
        if($update){
            return $this->success();
        }else{
            return $this->failed(-1,'失败');
        }

   }
    //生成订单
    public function addorder(Request $request){

        if(!$request->type){
            return $this->failed(-1,'请选择服务类型');
        }else{
            $params['type'] = $request->type;
        }
        if($request->hospitalstatus == 1){
            if(!$request->hospital_id){
                return $this->failed(-1,'请选择医院');
            }else{
                $params['hospital_id'] = $request->hospital_id;
            }
            if(!$request->department_id){
                return $this->failed(-1,'请选择科室');
            }else{
                $params['department_id'] = $request->department_id;
            }
        }else{

            if(!$request->hospital){
                return $this->failed(-1,'请填写医院');
            }else{
                $params['hospital'] = $request->hospital;
            }
            $params['hospital_id'] = 0;
            $params['department_id'] = 0;
        }

        if(!$request->visit_id){
            return $this->failed(-1,'请选择就诊人');
        }else{
            $params['visit_id'] = $request->visit_id;
        }

        //4 待办取药
        if($params['type'] == 4){
            if(isset($request->medicinal_type) && $request->medicinal_type){
                $params['medicinal_type'] = $request->medicinal_type;
            }else{
                return $this->failed(-1,'请选择药物类型');
            }

            if(isset($request->medicinal) && $request->medicinal){
                $params['medicinal'] = $request->medicinal;
            }else{
                return $this->failed(-1,'请输入药物名称');
            }
        }

        //代取结果
        if($params['type'] == 5){
            if(isset($request->resultType) && $request->resultType){
                $params['resultType'] = $request->resultType;
            }else{
                return $this->failed(-1,'请输入结果类型');
            }
        }



        if(!$request->accompany_time || !$request->is_status || !$request->accompany_times){
            return $this->failed(-1,'请选择服务时间');
        }else{
            $params['is_status'] = $request->is_status == 1?1:2;
            $params['accompany_time'] = $request->accompany_time;
            $params['accompany_times'] = $request->accompany_times;
        }

         if(!$request->description){
             return $this->failed(-1,'请填写需求描述');
         }else{
             $params['description'] = $request->description;
         }
        //5代表代取结果
        if($params['type'] != 5 && !$request->thumb_case){
            return $this->failed(-1,'请上传病例或清单');
        }else{
            $params['thumb_case'] = $request->thumb_case;
            if(is_array($params['thumb_case'])){
                $params['thumb_case'] = json_encode($params['thumb_case']);
            }
        }

        if(isset($request->companion_id) && $request->companion_id){
            $params['companion_id'] = $request->companion_id;
        }

        $accompany_time = explode('~',$params['accompany_time']);
        unset($params['accompany_time']);
        $params['accompany_start_time'] = $accompany_time[0];
        $params['accompany_end_time'] = $accompany_time[1];
        $params['ordernum'] = $this->create_order_no();
        if($request->coupan_id){
            $params['coupan_id'] = $request->coupan_id;
        }else{
            $params['coupan_id'] = 0;
        }
        DB::beginTransaction();
        try{
            //医院
            if($params['hospital_id']){
                $hospital = DB::table('hospital')->find($params['hospital_id']);
                $params['hospital'] = $hospital->name;
            }

            //科室
            if($params['department_id']){
                $department = DB::table('department')->find($params['department_id']);
                $params['department'] = $department->name;
            }


            //就诊人信息
            $visit = DB::table('visit')->find($params['visit_id']);
            $params['visit'] = $visit->name;

            $params['user_id'] = $this->user()->id;
            $params['created_at'] = date('Y-m-d H:i:s');
            $params['updated_at'] = date('Y-m-d H:i:s');
            $params['status'] = 2;
            //如果从陪诊师进来 那就不是随机选择陪诊人
            if(isset($params['companion_id']) && $params['companion_id']){
                $params['is_companion'] = 2;
            }

            $id = DB::table('order')->insertGetId($params);

            //订单服务的类型和后台数据的id相对应，所以这个直接用类型查询后台服务的价格
            $service = DB::table('service')->select('id','name','price')->find($params['type']);

            //订单价格*服务时间 = 订单价格
            $service->price = round($service->price*$params['accompany_times'],2);
            if($params['coupan_id']){
                $mycoupan = DB::table('mycoupan')->find($params['coupan_id']);

                $coupan = DB::table('coupan')->find($mycoupan->coupan_id);

                if($coupan->price >= $service->price){

                    return $this->failed(-3,'优惠券价格已超限');
                }

                $service->price = $service->price - $coupan->price;

                $coupan_price = $coupan->price;
                DB::table('mycoupan')->where('id',$params['coupan_id'])->update(['type'=>2]);

            }else{
                $coupan_price = 0;
            }
            //更新订单的价格
            DB::table('order')->where('id',$id)->update(['pay_price'=>$service->price,'coupan_price'=>$coupan_price]);
            DB::commit();
            return $this->success(['id'=>$id,'service'=>$service]);
        }catch(\Exception $e){
            DB::rollBack();
            return $this->failed(-2,'添加失败');
        }

    }

    //计算显示价格
    public function price(Request $request){

        $params = $this->validate($request, [
            'id'=>['required'],
            'accompany_times'=>['required']
        ]);

        $service = DB::table('service')->select('id','name','price')->find($params['id']);
        //订单价格*服务时间 = 订单价格
        $service->price = round($service->price*$params['accompany_times'],2);
        return $this->success($service->price);
    }


    //套餐订单支付
     public function orderpay(Request $request){

        $params = $this->validate($request, [
                'id'=>['required'],
                'service_id'=>['required'],
                'type'=>['required'],
                'price'=>['required']
            ]);

        //绑定微信  支付  暂时隐藏
        if(!$this->user()->openid){
            return $this->failed(-1,'请绑定微信');
        }

        $order = DB::table('order')->where([['id',$params['id']],['user_id',$this->user()->id]])->first();
        //print_r($order);die;

        if((time() - strtotime($order->created_at))/60 >15 ){

            DB::table('order')->where([['id',$params['id']],['user_id',$this->user()->id]])->update(['status'=>5]);
            return $this->failed(-2,'订单超时,已取消');
        }


        if($order->pay_price != $params['price']){
            return $this->failed(-3,'订单价格有误');
        }


        DB::beginTransaction();
        try{
            $service = DB::table('service')->find($params['service_id']);
            $data = [
                'ordernum'=>$order->ordernum,
                'description'=>'助医通支付服务',
                'attach'=>$service->name.'支付',
                'price'=>$order->pay_price,
                'openid'=>$this->user()->openid
            ];
            if($params['type'] == 1){
                $pay = new WechatController();
                $pays = $pay->pay($data);
            }

            DB::commit();
            // return $this->success($pays);
            return $this->success($pays);
        }catch(\Exception $e){
            DB::rollBack();
            return $this->failed(-1,'支付失败');
        }
    }

    //获取订单号
    public function create_order_no(){

        return date('ymd').substr(implode(NULL, array_map('ord', str_split(substr(uniqid(), 7, 13), 1))), 0, 8);
    }


    //订单详情
    public function detailorder(Request $request){

        $params = $this->validate($request, [
                'id'=>['required']
        ]);
        $where[] = ['id',$params['id']];
        if($this->user()->login_type == 1){
            $where[] = ['user_id',$this->user()->id];
        }
        if($this->user()->login_type == 2){
            $where[] = ['companion_id',$this->user()->id];
        }

        $order = DB::table('order')
        ->select('id','hospital','hospital_id','department','visit','visit_id','type','is_status','accompany_start_time','accompany_end_time','accompany_times','description','thumb_case','is_companion','companion','companion_time','companion_id','ordernum','pay_price','pay_type','pay_status','pay_time','status','medicinal_type','medicinal','created_at','thumb_cases','thumb_cases_time','hospitalstatus')
        ->where($where)
        ->first();

        if($order){

            $order->accompany_time = $order->accompany_start_time.' ~ '.$order->accompany_end_time;
            if($order->thumb_cases_time > $order->accompany_start_time){

                $penalty = DB::table('penalty')->where([['order_id',$order->id],['user_id',$this->user()->id]])->first();
                if(isset($penalty->id)){
                    $order->thumb_cases_num = $penalty->thumb_cases_num;
                    $order->penalty = $penalty->penalty;
                    $order->penalty_status = $penalty->status;
                }else{
                    $order->thumb_cases_num = ceil((strtotime($order->thumb_cases_time) - strtotime($order->accompany_start_time))/3600);
                    $setting = DB::table('setting')->where('title','like',"%罚金%")->first();
                    $order->penalty = $order->thumb_cases_num*$setting->value;
                    $order->penalty_status = 0;
                }

            }else{
                $order->penalty_status = 0;
                $order->thumb_cases_num = 0;
                $order->penalty = 0;
            }

            //求情就诊人的信息

            if($order->visit_id){
                $visit = DB::table('visit')->find($order->visit_id);
                $order->relation = $visit->relation == 1?'父母':($visit->relation == 2?'夫妻':($visit->relation == 3?'子女':($visit->relation == 4?'兄弟姐妹':($visit->relation == 5?'同事':($visit->relation == 6?'朋友':'本人')))));
            }
            //请求陪诊人信息
            if($order->companion_id){
                $companion = DB::table('users')->find($order->companion_id);
                $order->companion_phone = $companion->phone;
            }else{
                $order->companion_phone = '';
            }

            $order->thumb_cases = $order->thumb_cases?env('OSS_URL').$order->thumb_cases:'';
            if($order->hospital_id){
                $hospital = DB::table('hospital')->find($order->hospital_id);
                $order->hospital_thumb = $hospital->thumb?env('OSS_URL').$hospital->thumb:'';
                $order->hospital_logo = $hospital->logo?env('OSS_URL').$hospital->logo:'';
            }else{
                $order->hospital_thumb = '';
                $order->hospital_logo = '';
            }

            //服务的类行等于服务的id   相当于外键
            $service = DB::table('service')->find($order->type);
            $order->service_id = $order->type;
            $order->type = $service->name;
            if($order->thumb_case){
                $order->thumb_case = json_decode($order->thumb_case,true);
                foreach ($order->thumb_case as $key => &$value) {
                    $value = env('OSS_URL').$value;
                }
            }
        }
        return $this->success($order);

    }

    //罚金
    public function penalty(Request $request){

        $params = $this->validate($request, [
                'order_id'=>['required'],
                'type'=>['required']
        ]);

        //绑定微信  支付  暂时隐藏
        if(!$this->user()->app_openid){
            return $this->failed(-1,'请绑定微信');
        }
        $where[] = ['id',$params['order_id']];
        $where[] = ['companion_id',$this->user()->id];
        $order = DB::table('order')
        ->select('id','status','accompany_start_time','thumb_cases_time')
        ->where($where)
        ->first();

        //陪诊师状态和待服务的时候才能去支付
        if($this->user()->login_type == 2 && $order->status == 4){

            if($order->thumb_cases_time > $order->accompany_start_time){
                $params['thumb_cases_num'] = ceil((strtotime($order->thumb_cases_time) - strtotime($order->accompany_start_time))/3600);
                $penalty = DB::table('setting')->where('title','like',"%罚金%")->first();
                $params['penalty'] = $params['thumb_cases_num']*$penalty->value;
                $params['user_id'] = $this->user()->id;
                $params['ordernum'] = $this->create_order_no();
                try {
                    $penalty = DB::table('penalty')->where([['order_id',$params['order_id']],['user_id',$this->user()->id]])->first();
                    if($penalty){
                        DB::table('penalty')->where('id',$penalty->id)->update($params);
                    }else{
                       DB::table('penalty')->insertGetId($params);
                    }

                    $data = [
                        'ordernum'=>$params['ordernum'],
                        'description'=>'助医通支付服务',
                        'attach'=>'罚金',
                        'price'=>$params['penalty'],
                        'openid'=>$this->user()->app_openid
                    ];
                    if($params['type'] == 1){
                        $pay = new WechatController();
                        $pays = $pay->pay($data);
                    }
                    if($params['type'] == 2){
                        $pay = new WechatController();
                        $pays = $pay->pay($data);
                    }
                    return $this->success($pays);
                } catch (Exception $e) {
                    return $this->failed(-1,'支付失败');
                }
            }else{
                return $this->failed(-2,'未产生罚金');
            }
        }else{
            return $this->failed(-1,'支付失败');
        }
    }


    //status 传5是取消订单  传6是完成服务
    public function updateorder(Request $request){

        $params = $this->validate($request, [
                'id'=>['required'],
                'status'=>['required']
        ]);
        //取消订单
        if($params['status'] == 5){

            $order = DB::table('order')->where([['id',$params['id']],['user_id',$this->user()->id]])->first();

            if($order->status == 6){

                return $this->failed(-1,'订单已完成');

            }elseif($order->status == 5){

                return $this->failed(-2,'订单已取消');

            }elseif(in_array($order->status,[3,4])){

                if($order->accompany_start_time >= date('Y-m-d H:i:s')){
                    return $this->failed(-3,'订单已开始');
                }
                if($order->pay_type == 1){
                    $pay = new WechatController();
                    $pays = $pay->delpay($order);
                }
                if($order->pay_type == 2){
                    $pay = new WechatController();
                    $pays = $pay->delpay($order);
                }

            }else{
               DB::table('order')->where([['id',$params['id']],['user_id',$this->user()->id]])->update(['status'=>5]);
            }
        }

        //完成
        if($params['status'] == 6){

            DB::table('order')->where('id',$params['id'])->update(['status'=>6]);
        }

        return $this->success();
    }


    //陪诊人列表
    public function companion(Request $request){

        $companion = DB::table('users')
        ->select('id','name')
        ->where([['type',2],['status',1],['is_status',1]])
        ->whereJsonContains('service_type',(string)$request->service_type)
        ->get();
        return $this->success($companion);
    }

    //选择陪诊人
    public function addcompanion(Request $request){

            $params = $this->validate($request, [
                'id'=>['required'],
                'is_companion'=>['required'],
                'companion_id'=>[''],
            ]);
            if($params['is_companion'] == 2){
                if(!$params['companion_id']){
                    return $this->failed(-1,'companion_id必填');
                }
                $companion = DB::table('users')->find($params['companion_id']);
                $params['companion'] = $companion->name;
                $params['companion_time'] = date('Y-m-d H:i:s');
            }

            $params['status'] = 3;
            DB::table('order')->where('id',$params['id'])->update($params);
            return $this->success();
    }

    //去评价
    public function evaluate(Request $request){

            $params = $this->validate($request, [
                'order_id'=>['required'],
                'title'=>['required'],
                'thumb'=>['required'],
                'star'=>['required']
            ]);

            $data = DB::table('order')->find($params['order_id']);

            DB::beginTransaction();

            try{

                $params['user_id']= $this->user()->id;
                $params['evaluate_id']=$data->companion_id;
                $params['created_at']=date('Y-m-d H:i:s');
                $params['updated_at']=date('Y-m-d H:i:s');
                if(is_array($params['thumb'])){
                    $params['thumb'] = json_encode($params['thumb']);
                }

                DB::table('evaluate')->insertGetId($params);
                DB::table('users')->where('id',$data->companion_id)->increment('evaluate_num');
                DB::commit();
                return $this->success();
            }catch(\Exception $e){
                DB::rollBack();
                return $this->failed(-3,'评价失败');
            }

    }

    //优惠券
    public function coupan(Request $request){

            $params = $this->validate($request, [
                'type'=>['required']
            ]);


            if($params['type'] == 1){
                $where =[['mycoupan.type',1],['coupan.endtime','>=',date('Y-m-d H:i:s')],['user_id',$this->user()->id]];
            }
            //print_r($where);die;
            if($params['type'] == 2){
                $where = [['mycoupan.type',2],['mycoupan.user_id',$this->user()->id]];
            }

            if($params['type'] == 3){
                $where = [['coupan.endtime','<=',date('Y-m-d H:i:s')],['mycoupan.user_id',$this->user()->id]];
            }

            $coupan = DB::table('mycoupan')
                    ->select('mycoupan.id','coupan.title','coupan.price','coupan.starttime','coupan.endtime')
                    ->leftJoin('coupan','coupan.id','=','mycoupan.coupan_id')
                    ->where($where)
                    ->orderBy('mycoupan.id','desc')
                    ->get();
            foreach ($coupan as $key => &$value) {
                $value->starttime = date('Y-m-d',strtotime($value->starttime));
                $value->endtime = date('Y-m-d',strtotime($value->endtime));
            }
            return $this->success($coupan);
    }


}
