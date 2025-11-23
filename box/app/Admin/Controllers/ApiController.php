<?php

namespace App\Admin\Controllers;
use App\Models\Business;
use App\Models\Shop;
use Dcat\Admin\Http\Controllers\AdminController;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\DB;
class ApiController extends AdminController{

    public function region(Request $request,$level=1){

            $where[] = ['level',$level];
            $id = $request->input('q');
            if($id){
                $where[] = ['pid',$id];
            }
            //print_r($where);die;
            $region = DB::table('blind_city')->where($where)->get(['id', DB::raw('name as text')]);
            return response()->json($region);

    }

    public function type(Request $request){

            $type = DB::table('blind_type')->get(['id', DB::raw('name as text')]);
            return response()->json($type);

    }
    public function business(Request $request){

        $business = Business::get(['id', DB::raw('name as text')]);
        return response()->json($business);

    }
    public function rele(Request $request){

        $rele = Shop::get(['id', DB::raw('name as text')]);
        return response()->json($rele);

    }

}
