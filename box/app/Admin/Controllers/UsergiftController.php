<?php

namespace App\Admin\Controllers;

use App\Admin\Repositories\Usergift;
use Dcat\Admin\Form;
use Dcat\Admin\Grid;
use Dcat\Admin\Show;
use Dcat\Admin\Http\Controllers\AdminController;
use Dcat\Admin\Widgets\Table;
use Dcat\Admin\Widgets\Card;
use Illuminate\Support\Facades\DB;
class UsergiftController extends AdminController
{
    /**
     * Make a grid builder.
     *
     * @return Grid
     */
    protected $title = '礼物领用';
    protected function grid()
    {
        return Grid::make(new Usergift(['user','gift']), function (Grid $grid) {

            $grid->model()->orderBy('id','desc');
            $grid->column('gift.name',__('礼物名称'));
            $grid->column('user.user_name',__('领取人姓名'));
            $grid->column('user.phone',__('领取人电话'));
            $grid->column('user_name',__('收货人'));
            $grid->column('user_phone',__('收获电话'));
            $grid->column('user_address',__('领取人地址'));
            $grid->column('courier_num',__('发货单号'));
            $grid->column('courier_time',__('发货时间'));
            $grid->column('created_at', __('领取时间'));
            $grid->filter(function($filter){
                $filter->equal('courier_num','发货单号号');
                $filter->between('created_at', '领取时间')->datetime();
            });
            //$grid->disableActions();
            //$grid->disableEditButton();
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
        return Form::make(new Usergift(), function (Form $form) {
            $form->display('id');
            $form->text('courier_num', __('发货单号'))->required();
            $form->datetime('courier_time', __('发货时间'))->required();
        });
    }

}
