<?php

namespace App\Admin\Controllers;

use App\Admin\Repositories\Evaluate;
use Dcat\Admin\Form;
use Dcat\Admin\Grid;
use Dcat\Admin\Show;
use Dcat\Admin\Http\Controllers\AdminController;

class EvaluateController extends AdminController
{
    /**
     * Make a grid builder.
     *
     * @return Grid
     */
    protected $title = '评价管理';
    protected function grid()
    {
        return Grid::make(new Evaluate(['user','evaluate','order']), function (Grid $grid) {
            $grid->model()->orderBy('created_at','desc');
            $grid->column('title', __('评价内容'));
            $grid->column('thumb',__('图片'))->display(function ($thumb) {
                return $thumb;
            })->image(env('OSS_URL'), 100, 50);
            $grid->column('order.visit', __('就诊人'));
            $grid->column('user.name', __('评价人(用户)'));
            $grid->column('evaluate.name', __('被评价人(陪诊师)'));
            $grid->column('created_at', __('评价时间'));
            $grid->column('updated_at', __('修改时间'));
            $grid->disableCreateButton();
            // $grid->disableDeleteButton();
            $grid->disableFilter();
            $grid->disableRowSelector();
            $grid->disableViewButton();
            $grid->disableEditButton();
        });
    }
}
