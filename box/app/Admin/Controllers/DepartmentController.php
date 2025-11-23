<?php

namespace App\Admin\Controllers;

use App\Admin\Repositories\Department;
use Dcat\Admin\Form;
use Dcat\Admin\Grid;
use Dcat\Admin\Show;
use Dcat\Admin\Http\Controllers\AdminController;

class DepartmentController extends AdminController
{
    /**
     * Make a grid builder.
     *
     * @return Grid
     */
    protected $title = '科室管理';
    protected function grid()
    {
        return Grid::make(new Department(), function (Grid $grid) {
            $grid->column('id', __('Id'))->sortable();
            $grid->column('name', __('名称'));
            $grid->column('status',__('状态'))->using(\App\Models\Department::$status_maps);
            $grid->column('created_at', __('创建时间'));
            $grid->column('updated_at', __('修改时间'));
            //$grid->disableFilter();
            //$grid->disableRowSelector();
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
        return Form::make(new Department(), function (Form $form) {
            $form->display('id');
            $form->text('name', __('名称'))->required();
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
