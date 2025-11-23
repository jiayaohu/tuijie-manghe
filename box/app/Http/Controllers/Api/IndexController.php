<?php


namespace App\Http\Controllers\Api;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\DB;

class IndexController extends Controller{


    /**
     * Display a listing of the resource.
     * 首页
     * @return \Illuminate\Http\Response
     */
    public function index($name='北京市')
    {
        //轮播图
        $banner= DB::table('banner')->select('thumb')->where([['status',1],['title','like','%轮播%']])->orderBy('sort','desc')->orderBy('id','desc')->first();
        //print_r($banner);die;
        $thumb = json_decode($banner->thumb,true);
        //print_r($thumb);die;
        foreach ($thumb as $key => &$value) {
            $value = env('OSS_URL').$value;
        }

        $banner->thumb = $thumb;
        //栏目
        $column = DB::table('columns')->select('id','name','thumb')->where('status',1)->orderBy('sort','desc')->get();
        foreach ($column as $key => &$value) {
            $value->thumb = $value->thumb?env('OSS_URL').$value->thumb:'';
        }
        $region = DB::table('region')->where([['name',$name],['level',2]])->first();

        $hospital = DB::table('hospital')->select('id','name','logo','thumb','description','type','type1','type2','department_ids')->where([['province_id',$region->pid],['city_id',$region->id],['status',1],['recommend',1]])->limit(4)->orderBy('sort','desc')->orderBy('id','desc')->get();
        foreach ($hospital as $key => &$value) {

            $department_ids = json_decode($value->department_ids,true);
            $value->department = DB::table('department')->select('id','name')->where('status',1)->whereIn('id',$department_ids)->get();

            if($value->type == 4){
                $value->type = '三甲特等';
            }else{
                $str='';
                switch ($value->type) {
                    case '1':
                        $str.='一';
                        break;
                    case '2':
                        $str.='二';
                        break;
                    case '3':
                        $str.='三';
                        break;
                }
                switch ($value->type1) {
                    case '1':
                        $str.='甲';
                        break;
                    case '2':
                        $str.='已';
                        break;
                    case '3':
                        $str.='丙';
                        break;
                }
                $value->type =  $str;
            }
            $value->thumb = env('OSS_URL').$value->thumb;
            $value->logo = env('OSS_URL').$value->logo;
        }

        $user = DB::table('users')->select('id','name','avatar','star')->where([['type',2],['status',1]])->limit(6)->orderBy('sort','desc')->orderBy('id','desc')->get();

        $data = ['banner'=>$banner,'column'=>$column,'hospital'=>$hospital,'user'=>$user];
        return $this->success($data);
        //print_r($data);die;
    }


    //协议
    public function agreement(Request $request){
        $params = $this->validate($request, [
            'id' => ['required']
        ]);

        $agreement = DB::table('agreement')->find($params['id']);
        return $this->success($agreement);
    }

    //引导图
    public function guide(Request $request){

        $banner = DB::table('banner')->select('thumb')->find(2);
        if($banner->thumb){
            $thumb = json_decode($banner->thumb,true);
            foreach ($thumb as $key => &$value) {
                $value = env('OSS_URL').$value;
            }
            $banner->thumb = $thumb;
        }else{
            $banner->thumb = [];
        }

        return $this->success($banner);
    }

    //选择医院
    public function hospital(Request $request,$page=0){
        $limit=10;

        $name = $request->name;
        if ($request->page) {
            $page = $request->page;
        }

        $offset = $limit*$page;

        //先模糊搜索出科室   然后反查出医院
        $department_ids = [];
        if($name){
            $department_ids = DB::table('department')->select('id','name')->where('name','like','%'.$name.'%')->get()->toarray();
        }

        //dd($department_ids);
        if(!empty($department_ids)){
            $hospital_ids = [];
            foreach ($department_ids as $key => $value) {
                $hospital = DB::table('hospital')
                ->select('id')
                ->where('status',1)
                ->where(function ($query) use($value,$name){
                    $query->whereJsonContains('department_ids',(string)$value->id)
                        ->orwhere('name','like','%'.$name.'%');
                    })
                ->get();
                foreach ($hospital as $key1 => $value1) {
                    $hospital_ids[] = $value1->id;
                }
            }
            $hospital = DB::table('hospital')
            ->select('id','logo','thumb','name','type','type1','type2','description','department_ids')
            ->where('status',1)
            ->whereIn('id',$hospital_ids)
            ->limit($limit)
            ->offset($offset)
            ->orderBy('sort','desc')
            ->orderBy('id','desc')
            ->get();

        }else{

            $hospital = DB::table('hospital')
            ->select('id','logo','thumb','name','type','type1','type2','description','department_ids')
            ->where('status',1)
            ->where('name','like','%'.$name.'%')
            ->limit($limit)
            ->offset($offset)
            ->orderBy('sort','desc')
            ->orderBy('id','desc')
            ->get();

        }
        //dd($hospital);
        foreach ($hospital as $key => &$value) {
            $value->thumb = env('OSS_URL').$value->thumb;
            $department_ids = json_decode($value->department_ids,true);
            $value->department = DB::table('department')->select('id','name')->where('status',1)->whereIn('id',$department_ids)->get();
            if($value->type == 4){
                $value->type = '三甲特等';
            }else{
                $str='';
                switch ($value->type) {
                    case '1':
                        $str.='一';
                        break;
                    case '2':
                        $str.='二';
                        break;
                    case '3':
                        $str.='三';
                        break;
                }
                switch ($value->type1) {
                    case '1':
                        $str.='甲';
                        break;
                    case '2':
                        $str.='已';
                        break;
                    case '3':
                        $str.='丙';
                        break;
                }
                $value->type =  $str;
            }
        }
        return $this->success($hospital);

    }


    //医院详情
    public function detailhospital(Request $request){

        $params = $this->validate($request, [
                'id'=>['required']
            ]);
        $hospital = DB::table('hospital')->select('id','thumb','name','type','type1','type2','description','department_ids')->find($params['id']);
        $hospital->thumb = env('OSS_URL').$hospital->thumb;

        $department_ids = json_decode($hospital->department_ids);
        $department = DB::table('department')->select('name')->where('status',1)->whereIn('id',$department_ids)->get();

        if(!empty($department)){
            $name = '';
            foreach ($department as $key => $value) {
                $name .= $value->name;
                if($key < count($department)-1){
                    $name .= ',';
                }
            }

            $hospital->department = $name??'';
        }else{
            $hospital->department = '';
        }
        if($hospital->type == 4){
            $hospital->type = '三甲特等';
        }else{
            $str='';
            switch ($hospital->type) {
                case '1':
                    $str.='一';
                    break;
                case '2':
                    $str.='二';
                    break;
                case '3':
                    $str.='三';
                    break;
            }
            switch ($hospital->type1) {
                case '1':
                    $str.='甲';
                    break;
                case '2':
                    $str.='已';
                    break;
                case '3':
                    $str.='丙';
                    break;
            }
            $hospital->type =  $str;
        }
        return $this->success($hospital);

    }

    //服务列表
    public function service(Request $request){
        $service_type = [];
        if($request->id){

            $user = DB::table('users')->find($request->id);
            if(!$user){
               return  $this->failed(-1,'该用户不存在');
            }
            if(!$user->service_type){
                return $this->failed(-1,'没有可服务类型');
            }
            $service_type = json_decode($user->service_type,true);
        }
        if($service_type){
            $service = DB::table('service')
                    ->where('status',1)
                    ->whereIn('id',$service_type)
                    ->get();
        }else{
            $service = DB::table('service')
                    ->where('status',1)
                    ->get();
        }

        foreach ($service as $key => &$value) {
            $value->thumb = env('OSS_URL').$value->thumb;
            $pattern = '/\<img/';
            $replacement = '<img style="width:100%" ';
            $value->content = preg_replace($pattern, $replacement, $value->content);
            $value->content1 = preg_replace($pattern, $replacement, $value->content1);
        }

        return $this->success($service);

    }

    //服务详情
    public function detailservice(Request $request){

        $params = $this->validate($request, [
            'id' => ['required'],
        ]);
        $service = DB::table('service')->find($params['id']);

        $service->thumb = env('OSS_URL').$service->thumb;
        $pattern = '/\<img/';
        $replacement = '<img style="width:100%" ';
        $service->content = preg_replace($pattern, $replacement, $service->content);
        $service->content1 = preg_replace($pattern, $replacement, $service->content1);
        return $this->success($service);
    }

    //公共配置
    public function setting(Request $request){
        $params = $this->validate($request, [
            'title' => ['required'],
        ]);
        $data = DB::table('setting')->where('title','like','%'.$params['title'].'%')->first();
        return $this->success($data);
    }


}
