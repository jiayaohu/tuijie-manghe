<?php

namespace App\Admin\Controllers;

use App\Admin\Repositories\Service;
use Dcat\Admin\Form;
use Dcat\Admin\Grid;
use Dcat\Admin\Show;
use Dcat\Admin\Http\Controllers\AdminController;

class ServiceController extends AdminController
{
    /**
     * Make a grid builder.
     *
     * @return Grid
     */
    protected $title = '服务价格';
    protected function grid()
    {   
        return Grid::make(new Service(), function (Grid $grid) {
            $grid->column('id', __('Id'));
            $grid->column('name', __('服务名称'));
            $grid->column('price',__('服务价格/小时'));
            $grid->column('description', __('简介'));
            $grid->column('thumb',__('图片'))->display(function ($thumb) {
                return $thumb;
            })->image(env('OSS_URL'), 100, 50);
            $grid->column('status',__('状态'))->using(\App\Models\Hospital::$status_maps);
            $grid->column('service_tag', __('服务标签'))->display(function($status){
                return $status == 1?"专业":($status == 2?'热门':'--');
            });
            $grid->column('created_at', __('创建时间'));
            $grid->column('updated_at', __('修改时间'));

            $grid->disableFilter();
            $grid->disableRowSelector();
            $grid->disableViewButton();
            $grid->disableDeleteButton();
            $grid->disableCreateButton();
        });
    }

    

    /**
     * Make a form builder.
     *
     * @return Form
     */
    protected function form()
    {
        return Form::make(new Service(), function (Form $form) {
            $form->display('id');
            $form->text('name', __('服务名称'))->required();
            $form->currency('price','服务价格/小时')->symbol('￥')->required();
            $form->textarea('description', __('简介'))->required();
            $form->image('thumb',__('图片'))->required()->autoUpload()->uniqueName()->saving(function ($value)
            {
                return $value??'';
            });
            $form->editor('content','服务内容');
            $form->editor('content1','服务须知');
            $form->select('service_tag', __('标签'))->options([1=>'专业',2=>'热门']);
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
