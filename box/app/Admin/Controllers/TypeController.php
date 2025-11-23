<?php

namespace App\Admin\Controllers;

use App\Admin\Repositories\Type;
use Dcat\Admin\Form;
use Dcat\Admin\Grid;
use Dcat\Admin\Show;
use Dcat\Admin\Http\Controllers\AdminController;

class TypeController extends AdminController
{
    /**
     * Make a grid builder.
     *
     * @return Grid
     */
    protected $title = '卡券分类';
    protected function grid()
    {
        return Grid::make(new Type(), function (Grid $grid) {
            $grid->column('id', __('Id'));
            $grid->column('name', __('名称'));
            $grid->column('status',__('状态'))->using(\App\Models\Type::$status_maps);
            $grid->column('created_at', __('创建时间'));
            $grid->column('updated_at', __('修改时间'));

            $grid->disableFilter();
            $grid->disableRowSelector();
            $grid->disableViewButton();
            //$grid->disableDeleteButton();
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
        return Form::make(new Type(), function (Form $form) {
            $form->display('id');
            $form->text('name', __('分类名称'))->required();
            $form->radio('status',__('状态'))->options([0 => '启用',1=> '禁止'])->default(0);
            $form->display('created_at');
            $form->display('updated_at');
        });
    }
}
