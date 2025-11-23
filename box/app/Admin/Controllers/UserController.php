<?php

namespace App\Admin\Controllers;

use App\Admin\Repositories\User;
use Dcat\Admin\Form;
use Dcat\Admin\Grid;
use Dcat\Admin\Show;
use Dcat\Admin\Http\Controllers\AdminController;
use Illuminate\Support\Facades\DB;
use Dcat\Admin\Widgets\Table;
use Dcat\Admin\Admin;
use Dcat\Admin\Widgets\Tab;
class UserController extends AdminController
{

    /**
     * Make a grid builder.
     *
     * @return Grid
     */
    protected $title = '用户信息';
    protected function grid()
    {
        return Grid::make(new User(['rec']), function (Grid $grid) {
            //获取当前身份类型
            $type = isset($_GET['_selector']['user_type'])?$_GET['_selector']['user_type']:0;
            $grid->selector(function (Grid\Tools\Selector $selector) {
                $selector->selectone('user_type', '身份类型', [
                    0 => '普通用户',
                    1 => '商家',
                    2 => '代理',
                ]);
            });
            if($type){
                if($type == 1){
                    $grid->model()->where('bus_rele_id',0);
                }
                if($type == 2){
                    $grid->model()->where('broker_rele_id',0);
                }

            }
            $grid->column('id')->sortable();
            $grid->column('avatar',__('头像'))->display(function ($avatar) {
                return $avatar;
            })->image(env('OSS_URL'), 100, 50);
            $grid->column('user_name','真实姓名');
           // $grid->column('nickname','昵称');
            $grid->column('phone','手机号');
            $grid->column('sex','性别')->display(function ($sex) {
                return $sex==0?'男':($sex==1?'女':'未知');
            });
            $grid->column('user_type','身份')->display(function ($type) {
                return $type == 0?'普通用户':($type == 1?'商家':'代理');
            });
            $grid->column('rec','父级信息')->display(function ($rec) {
                return $rec?'姓名:'.$rec['user_name'].'/电话:'.$rec['phone']:'--';
            });
            if($type == 1){
                $grid->column('business','下属店员')->display(function ($business){
                    return DB::table('blind_user')->where('bus_rele_id',$this->id)->count();
                })->modal(function ($modal) {
                    $modal->title('下属店员');
                    $user = DB::table('blind_user')->select('user_name','phone','sex')->where('bus_rele_id',$this->id)->get()->toarray();
                    foreach ($user as $key => &$value) {
                        $value->sex = $value->sex == 1?'男':'女';
                    }
                    $titles = [
                        '姓名',
                        '电话',
                        '性别'
                    ];

                    return Table::make($titles, $user);
                });
            }

            if($type == 2){
                $grid->column('broker','下属业务员')->display(function ($broker){
                    return DB::table('blind_user')->where('broker_rele_id',$this->id)->count();
                })->modal(function ($modal) {
                    $modal->title('下属店员');
                    $user = DB::table('blind_user')->select('user_name','phone','sex')->where('broker_rele_id',$this->id)->get()->toarray();
                    foreach ($user as $key => &$value) {
                        $value->sex = $value->sex == 1?'男':'女';
                    }
                    $titles = [
                        '姓名',
                        '电话',
                        '性别'
                    ];

                    return Table::make($titles, $user);
                });
            }
            $grid->column('user_purse','余额')->display(function ($user_purse) {

                $user_purse = DB::table('blind_user_purse')->where([['user_id',$this->id],['type',$this->user_type]])->first();
                return $user_purse?$user_purse->balance:0;
            });
            $grid->column('status','状态')->display(function ($status) {
                    return $status == 1?'禁用':'正常';
                });
            $grid->column('created_at');
            $grid->column('updated_at')->sortable();
            $grid->disableViewButton();
            $grid->actions(function (Grid\Displayers\Actions $actions) {
//                if($actions->row->type == 1){
//                    $actions->disableEdit();
//                }

            });

            $grid->filter(function($filter){

                // 在这里添加字段过滤器
                $filter->equal('id','ID');
                $filter->like('user_name','姓名');
                //$filter->like('nickname','昵称');
                $filter->like('phone','手机号');
                $filter->equal('sex','性别')->select([0 =>'男',1=>'女']);
                $filter->equal('status','状态')->select([0=>'正常',1=>'禁用']);
                $filter->between('created_at', '创建时间')->datetime();
            });

            $grid->header(function ($collection) use ($grid) {
                $query = \App\Models\User::query();
                // 拿到表格筛选 where 条件数组进行遍历
                $grid->model()->getQueries()->unique()->each(function ($value) use (&$query) {
                    if (in_array($value['method'], ['paginate', 'get', 'orderBy', 'orderByDesc'], true)) {
                        return;
                    }

                    $query = call_user_func_array([$query, $value['method']], $value['arguments'] ?? []);
                });

                $count = $query->count();

                $str = "<p style='color:red;font-size:20px;margin-top:20px'>用户数量:".$count."</p>";
                return $str;
            });

        });
    }

    /**
     * Make a form builder.
     *
     * @return Form
     */
    protected function form()
    {
        return Form::make(new User(), function (Form $form) {
            $form->display('id');
            $form->text('user_name','真实姓名')->required();
            //$form->text('nickname','昵称');
            $form->text('phone','手机号')->required();
            $form->date('birthday','生日')->required();
            $form->select('sex','性别')->options([0=>'男',1=>'女'])->saving(function ($value)
            {
                return $value?$value:0;
            })->required();
            $form->image('avatar','头像')->autoUpload()->uniqueName()->saving(function ($value)
            {
                return $value??'';
            });
            $form->radio('user_type','身份')->options([0=>'普通用户',1=>'商户',2=>'代理'])->default(0)->saving(function ($value)
            {
                return $value?$value:0;
            })->required();
            $form->display('created_at');
            $form->display('updated_at');
        });
    }
}
