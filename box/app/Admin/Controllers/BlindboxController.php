<?php

namespace App\Admin\Controllers;

use App\Admin\Repositories\Commodity;
use Dcat\Admin\Form;
use Dcat\Admin\Grid;
use Dcat\Admin\Show;
use Dcat\Admin\Http\Controllers\AdminController;

class BlindboxController extends AdminController
{
    /**
     * Make a grid builder.
     *
     * @return Grid
     */
    protected $title = '盲盒管理';
    protected function grid()
    {
        return Grid::make(new Commodity(['business','type','rele']), function (Grid $grid) {
            $grid->model()->where('type',0);
            $grid->column('id', __('Id'));
            $grid->model()->orderBy('audit_status','asc');
            $grid->column('type.name', __('所属分类'));
            $grid->column('rele.name', __('所属商圈'));
            $grid->column('business.name', __('所属商家'));
            $grid->column('name', __('盲盒名称'));
            $grid->column('sex',__('性别限制'))->using(\App\Models\Commodity::$sex_maps);
            $grid->column('cover_img',__('封面图'))->display(function ($thumb) {
                return $thumb;
            })->image(env('OSS_URL'), 100, 50);
            $grid->column('detail_img',__('详情图'))->display(function ($thumb) {
                return $thumb;
            })->image(env('OSS_URL'), 100, 50);
            $grid->column('status',__('状态'))->using(\App\Models\Commodity::$status_maps);
            $grid->column('audit_status',__('审核状态'))->using(\App\Models\Commodity::$audit_status_maps);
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
        return Form::make(new Commodity(), function (Form $form) {
            $form->display('id');
            $form->select('type_id', __('所属分类'))->options('/api/type')->required();
            $form->select('rele_id', __('所属商圈'))->options('/api/rele')->required();
            $form->select('bus_id', __('所属商家'))->options('/api/business')->required();
            $form->text('name', __('服务名称'))->disable();
            $form->currency('price', __('价格'))->symbol('￥')->disable();
            $form->currency('lineation_price', __('划线价格'))->symbol('￥')->disable();
            $form->radio('sex', __('性别限制'))->options([0=>'不限',1=>'男',2=>'女'])->default(0);
            $form->multipleImage('cover_img','封面图')->autoUpload()->uniqueName()->saving(function ($value)
            {
                return $value??'';
            })->disable();
            $form->multipleImage('detail_img','详情图')->autoUpload()->uniqueName()->saving(function ($value)
            {
                return $value??'';
            })->disable();
            $form->editor('content','内容')->disable();
            $form->date('expired_time','到期时间')->disable();
            $form->number('hair_num','发行量')->disable();
            $form->number('hair_num_day','日发行量')->disable();
            $form->number('sent_num','已发量')->disable();
            $form->number('rede_num','已兑量')->disable();
            $form->number('return_num','退卡量')->disable();
            $form->currency('prepay_price', __('预付金额'))->symbol('￥')->disable();
            $form->currency('used_price', __('已用金额'))->symbol('￥')->disable();
            $form->currency('return_price', __('退还金额'))->symbol('￥')->disable();
            $form->radio('status',__('状态'))->options([0 => '启用',1=> '禁止'])->default(0);
            if($form->model()->audit_status == 0){
                $form->radio('audit_status',__('审核'))->options([1 => '通过',2=> '拒绝'])->default(0)->saving(function ($value)
                {
                    return $value?$value:0;
                });
                $form->textarea('audit_content',__('审核理由'));
            }
            $form->display('created_at','申请时间');
            $form->display('updated_at');
        });
    }
}
