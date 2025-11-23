<?php

namespace App\Admin\Controllers;

use App\Admin\Repositories\Agreements;
use Dcat\Admin\Form;
use Dcat\Admin\Grid;
use Dcat\Admin\Show;
use Dcat\Admin\Http\Controllers\AdminController;

class AgreementsController extends AdminController
{
    /**
     * Make a grid builder.
     *
     * @return Grid
     */
    protected $title = '协议列表';
    protected function grid()
    {
        return Grid::make(new Agreements(), function (Grid $grid) {
            $grid->column('id', __('Id'));
            $grid->column('title', __('协议名称'));
            //$grid->column('status',__('状态'))->using(\App\Models\Agreements::$status_maps);
            $grid->column('created_at', __('创建时间'));
            $grid->column('updated_at', __('修改时间'));
            $grid->disableFilter();
            $grid->disableRowSelector();
            $grid->disableViewButton();
            $grid->disableCreateButton();
            $grid->disableDeleteButton();
        });
    }



    /**
     * Make a form builder.
     *
     * @return Form
     */
    protected function form()
    {
        return Form::make(new Agreements(), function (Form $form) {
            $form->display('id');
            $form->text('title', __('名称'))->required();
            $form->editor('content','内容');
//            $form->switch('status','状态')->customFormat(function ($v) {
//                return $v == '1' ? 1 : 2;
//            })
//                ->saving(function ($v) {
//                    return $v ? '1' : '2';
//                })->default(1);
            $form->display('created_at');
            $form->display('updated_at');
        });
    }
}
