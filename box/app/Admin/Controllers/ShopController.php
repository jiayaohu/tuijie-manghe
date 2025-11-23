<?php

namespace App\Admin\Controllers;

use App\Admin\Repositories\Shop;
use Dcat\Admin\Form;
use Dcat\Admin\Grid;
use Dcat\Admin\Show;
use Dcat\Admin\Http\Controllers\AdminController;

class ShopController extends AdminController
{
    /**
     * Make a grid builder.
     *
     * @return Grid
     */
    protected $title = '商圈管理';
    protected function grid()
    {
        return Grid::make(new Shop(['province','city','area']), function (Grid $grid) {
            $grid->column('id', __('Id'))->sortable();
            $grid->column('name', __('名称'));
            $grid->column('province.name', __('省'));
            $grid->column('city.name', __('市'));
            $grid->column('area.name', __('区'));
            $grid->column('status',__('状态'))->using(\App\Models\Shop::$status_maps);
            $grid->column('created_at', __('创建时间'));
            $grid->column('updated_at', __('修改时间'));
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
        return Form::make(new Shop(), function (Form $form) {
            $form->display('id');
            $form->select('province_id','省')->options('/api/region/1')->load('city_id', '/api/region/2')->value(110000000000);
            $form->select('city_id','市')->load('area_id', '/api/region/3');
            $form->select('area_id','区');
            $form->text('name', __('名称'))->required();
            $form->radio('status',__('状态'))->options([0 => '启用',1=> '禁止'])->default(0);
            $form->display('created_at');
            $form->display('updated_at');
        });
    }
}
