<?php

namespace App\Admin\Controllers;

use App\Admin\Repositories\Blindgift;
use Dcat\Admin\Form;
use Dcat\Admin\Grid;
use Dcat\Admin\Show;
use Dcat\Admin\Http\Controllers\AdminController;

class BlindgiftController extends AdminController
{
    /**
     * Make a grid builder.
     *
     * @return Grid
     */
    protected $title = '礼物管理';
    protected function grid()
    {
        return Grid::make(new Blindgift(), function (Grid $grid) {
            $grid->column('id', __('Id'));
            $grid->column('name', __('礼物名称'));
            $grid->column('price', __('价格'));
            $grid->column('inventory', __('库存'));
            $grid->column('img',__('封面图'))->display(function ($img) {
                return $img;
            })->image(env('OSS_URL'), 100, 50);
            $grid->column('status',__('状态'))->using(\App\Models\Commodity::$status_maps);

            $grid->column('created_at', __('创建时间'));
            $grid->column('updated_at', __('修改时间'));

            $grid->disableFilter();
            $grid->disableRowSelector();
            $grid->disableViewButton();
            $grid->disableDeleteButton();
            //$grid->disableCreateButton();
        });
    }



    /**
     * Make a form builder.
     *
     * @return Form
     */
    protected function form()
    {
        return Form::make(new Blindgift(), function (Form $form) {
            $form->display('id');
            $form->text('name', __('礼物名称'));
            $form->currency('price', __('价格'))->symbol('￥');
            $form->number('inventory', __('库存'));
            $form->image('img',__('图片'))->required()->autoUpload()->uniqueName()->saving(function ($value){
                return $value??'';
            });
            $form->radio('status',__('状态'))->options([0 => '启用',1=> '禁止'])->default(0);
            $form->display('created_at','申请时间');
            $form->display('updated_at');
        });
    }
}
