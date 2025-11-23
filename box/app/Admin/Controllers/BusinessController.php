<?php

namespace App\Admin\Controllers;

use App\Admin\Repositories\Business;
use Dcat\Admin\Form;
use Dcat\Admin\Grid;
use Dcat\Admin\Show;
use Dcat\Admin\Http\Controllers\AdminController;

class BusinessController extends AdminController
{
    /**
     * Make a grid builder.
     *
     * @return Grid
     */
    protected $title = '商家管理';
    protected function grid()
    {
        return Grid::make(new Business(['rec','rele','province','city','area']), function (Grid $grid) {
            $grid->model()->orderBy('auth_status','asc');
            $grid->column('id', __('Id'))->sortable();
            $grid->column('rec.user_name','所属代理');
            $grid->column('rele.name','所属商圈');
            $grid->column('province.name','省');
            $grid->column('city.name','市');
            $grid->column('area.name','区');
            $grid->column('name', __('名称'));
            $grid->column('nick_name', __('简称'));
            $grid->column('auth_status',__('审核状态'))->using(\App\Models\Business::$auth_status_maps);
            $grid->column('auth_content', __('审核理由'));
            $grid->column('contact', __('联系人'));
            $grid->column('phone', __('联系电话'));
            $grid->column('manager_phone', __('管理员电话'));
            $grid->column('img',__('图片'))->display(function ($img) {
                return $img;
            })->image(env('OSS_URL'), 100, 50);
            $grid->column('licence_img',__('执照'))->display(function ($licence_img) {
                return $licence_img;
            })->image(env('OSS_URL'), 100, 50);
            $grid->column('score', __('评分'));
            $grid->column('balance', __('可提现金额'));
            $grid->column('amount', __('总金额'));
            $grid->column('address', __('地址'));
            $grid->column('longitude', __('经度'));
            $grid->column('latitude', __('维度'));
            $grid->column('gzh_code',__('公众号二维码'))->display(function ($gzh_code) {
                return $gzh_code;
            })->image(env('OSS_URL'), 100, 50);
            $grid->column('qywx_code',__('企业微信二维码'))->display(function ($qywx_code) {
                return $qywx_code;
            })->image(env('OSS_URL'), 100, 50);
            $grid->column('status',__('状态'))->using(\App\Models\Business::$status_maps);
            $grid->column('created_at', __('创建时间'));
            $grid->column('updated_at', __('修改时间'));
            $grid->disableFilter();
            $grid->disableRowSelector();
            $grid->disableViewButton();
            $grid->disableCreateButton();
            $grid->disableDeleteButton();
            $grid->disableBatchActions();
            $grid->scrollbarX();
        });
    }



    /**
     * Make a form builder.
     *
     * @return Form
     */
    protected function form()
    {
        return Form::make(new Business(), function (Form $form) {
            $form->display('id');
            if($form->model()->auth_status == 0){
                $form->radio('auth_status',__('审核'))->options([0 => '通过',1=> '拒绝'])->default(0)->saving(function ($value)
                {
                    return $value?$value:0;
                });
                $form->textarea('auth_content',__('审核理由'));
            }
            $form->radio('status',__('状态'))->options([0 => '启用',1=> '禁止'])->default(0);
            $form->display('created_at');
            $form->display('updated_at');
        });
    }
}
