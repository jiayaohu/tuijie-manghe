<?php

namespace App\Admin\Controllers;

use App\Admin\Actions\Grid\Commissions;
use App\Admin\Repositories\Commission;
use Dcat\Admin\Form;
use Dcat\Admin\Grid;
use Dcat\Admin\Show;
use Dcat\Admin\Http\Controllers\AdminController;
use Dcat\Admin\Widgets\Table;
use Dcat\Admin\Widgets\Card;
use Illuminate\Support\Facades\DB;
class CommissionController extends AdminController
{
    /**
     * Make a grid builder.
     *
     * @return Grid
     */
    protected $title = '提现记录';
    protected function grid()
    {
        return Grid::make(new Commission(['user']), function (Grid $grid) {

            $grid->model()->where('type',3);
            $grid->model()->orderBy('status','asc');
            $grid->column('id', __('Id'));
            $grid->column('user_type', __('身份'))->display(function ($user_type){
                return $user_type == 2?'代理':($user_type == 1?'商家':'普通用户');
            });

            $grid->column('user.user_name', __('用户姓名'));
            $grid->column('user.phone', __('用户电话'));
            $grid->column('price', __('金额'));
            $grid->column('created_at', __('申请时间'));
            $grid->column('status', __('审核状态'))->display(function ($status){
                return $status == 2?'拒绝':($status == 1?'通过':'待审核');
            });
            $grid->column('update_at', __('审批时间'));
            $grid->actions(function (Grid\Displayers\Actions $actions) {

                if($this->status == 0){
                    $actions->append(new Commissions());
                }

            });
            $grid->disableEditButton();
            $grid->disableRowSelector();
            $grid->disableViewButton();
            $grid->disableDeleteButton();
            $grid->disableCreateButton();

        });
    }

}
