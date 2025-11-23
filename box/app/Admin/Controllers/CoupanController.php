<?php

namespace App\Admin\Controllers;

use App\Admin\Repositories\Coupan;
use Dcat\Admin\Form;
use Dcat\Admin\Grid;
use Dcat\Admin\Show;
use Dcat\Admin\Http\Controllers\AdminController;

class CoupanController extends AdminController
{
    /**
     * Make a grid builder.
     *
     * @return Grid
     */
    protected $title = '优惠券管理';
    protected function grid()
    {   
        return Grid::make(new Coupan(), function (Grid $grid) {
            $grid->model()->orderBy('id','desc');
            $grid->column('id', __('Id'))->sortable();
            $grid->column('title', __('名称'));
            $grid->column('price', __('价格'));
            // $grid->column('useprice', __('可用价格'));
            $grid->column('starttime', __('开始时间'));
            $grid->column('endtime', __('结束时间'));
            $grid->column('status',__('状态'))->using(\App\Models\Coupan::$status_maps);
            $grid->column('created_at', __('创建时间'));
            $grid->column('updated_at', __('修改时间'));

            $grid->disableFilter();
            $grid->disableRowSelector();
            $grid->disableViewButton();
        });
    }

    

    /**
     * Make a form builder.
     *
     * @return Form
     */
    protected function form()
    {
        return Form::make(new Coupan(), function (Form $form) {
            $form->display('id');
            $form->text('title', __('标题'))->required();
            $form->currency('price','价格')->symbol('￥');
            // $form->currency('useprice','useprice')->symbol('￥');
            $form->datetime('starttime','开始时间')->required();
            $form->datetime('endtime','结束时间')->required();           
            $form->switch('status','状态')->customFormat(function ($v) {
                return $v == '1' ? 1 : 2;
            })
                ->saving(function ($v) {
                    return $v ? '1' : '2';
                })->default(1);
            $form->display('created_at');
            $form->display('updated_at');
        });
    }
}
