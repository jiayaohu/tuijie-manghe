<?php

namespace App\Admin\Controllers;

use App\Admin\Repositories\Lottery;
use Dcat\Admin\Form;
use Dcat\Admin\Grid;
use Dcat\Admin\Show;
use Dcat\Admin\Http\Controllers\AdminController;

class LotteryController extends AdminController
{
    /**
     * Make a grid builder.
     *
     * @return Grid
     */
    protected $title = '抽奖图';
    protected function grid()
    {
        return Grid::make(new Lottery(), function (Grid $grid) {
            $grid->column('id', __('Id'));
            $grid->column('name', __('名称'));
            $grid->column('type',__('状态'))->display(function ($type) {
                return  $type==1 ? '生日' : ($type == 2?'节日':'通用');
            });
            $grid->column('img',__('图片'))->display(function ($img_url) {
                return $img_url;
            })->image(env('OSS_URL'), 100, 50);
            $grid->column('status',__('状态'))->display(function ($status) {
                return  $status==1 ? '下架' : '上架';
            });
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
        return Form::make(new Lottery(), function (Form $form) {
            $form->display('id');
            $form->text('name', __('名称'))->required();
            $form->radio('type','类型')->options([0=>'通用',1=>'生日',2=>'节日']);
            $form->image('img',__('图片'))->required()->autoUpload()->uniqueName()->saving(function ($value){
                return $value??'';
            });
            $form->file('mp3',__('音乐'))->required()->autoUpload()->uniqueName()->saving(function ($value){
                return $value??'';
            });
            $form->editor('content', __('内容'));
            $form->radio('status','状态')->options([0=>'上架',1=>'下架']);
            $form->display('created_at');
            $form->display('updated_at');
        });
    }
}
