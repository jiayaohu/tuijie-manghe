<?php

namespace App\Admin\Controllers;

use App\Admin\Repositories\Box;
use Dcat\Admin\Form;
use Dcat\Admin\Grid;
use Dcat\Admin\Show;
use Dcat\Admin\Http\Controllers\AdminController;

class BoxController extends AdminController
{
    /**
     * Make a grid builder.
     *
     * @return Grid
     */
    protected $title = '礼盒';
    protected function grid()
    {
        return Grid::make(new Box(), function (Grid $grid) {
            $grid->column('id', __('Id'));
            $grid->column('sort', __('排序'));
            $grid->column('name', __('名称'));
            $grid->column('img',__('图片'))->display(function ($img_url) {
                return $img_url;
            })->image(env('OSS_URL'), 100, 50);
//            $grid->column('status',__('状态'))->display(function ($status) {
//                return  $status==1 ? '下架' : '上架';
//            });
            $grid->column('created_at', __('创建时间'));
            $grid->column('updated_at', __('修改时间'));
            //$grid->disableCreateButton();
            //$grid->disableDeleteButton();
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
        return Form::make(new Box(), function (Form $form) {
            $form->display('id');
            $form->text('name', __('名称'))->required();
            $form->image('img',__('图片'))->required()->autoUpload()->uniqueName()->saving(function ($value){
                return $value??'';
            });
            $form->file('audio',__('文件'))->required()->autoUpload()->uniqueName()->saving(function ($value){
                return $value??'';
            });
            $form->number('sort','序号');
//            $form->switch('status','状态')->customFormat(function ($v) {
//                return $v == '1' ? 1 : 0;
//            })
//                ->saving(function ($v) {
//                    return $v ? '1' : '0';
//                })->default(0);
            $form->display('created_at');
            $form->display('updated_at');
        });
    }
}
