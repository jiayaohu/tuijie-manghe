<?php

namespace App\Admin\Controllers;

use App\Admin\Repositories\Banner;
use Dcat\Admin\Form;
use Dcat\Admin\Grid;
use Dcat\Admin\Show;
use Dcat\Admin\Http\Controllers\AdminController;

class BannerController extends AdminController
{
    /**
     * Make a grid builder.
     *
     * @return Grid
     */
    protected $title = '轮播图';
    protected function grid()
    {
        return Grid::make(new Banner(), function (Grid $grid) {
            $grid->column('id', __('Id'));
            $grid->column('sort', __('排序'));
            $grid->column('title', __('名称'));
            $grid->column('img_url',__('图片'))->display(function ($img_url) {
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
        return Form::make(new Banner(), function (Form $form) {
            $form->display('id');
            $form->text('title', __('名称'))->required();
            $form->image('img_url',__('图片'))->required()->autoUpload()->uniqueName()->saving(function ($value){
                return $value??'';
            });
            $form->editor('content', __('内容'))->required();
            $form->number('sort','序号');
//            $form->switch('status')->customFormat(function ($v) {
//                return $v == '0' ? 0 : 1;
//            })
//                ->saving(function ($v) {
//                    return $v ? '0' : '1';
//                })->default(0);
            $form->display('created_at');
            $form->display('updated_at');
        });
    }
}
