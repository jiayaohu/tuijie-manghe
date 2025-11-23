<?php

namespace App\Admin\Controllers;

use App\Admin\Repositories\Order;
use Dcat\Admin\Form;
use Dcat\Admin\Grid;
use Dcat\Admin\Show;
use Dcat\Admin\Http\Controllers\AdminController;
use Dcat\Admin\Widgets\Table;
use Dcat\Admin\Widgets\Card;
use Illuminate\Support\Facades\DB;
class OrderController extends AdminController
{
    /**
     * Make a grid builder.
     *
     * @return Grid
     */
    protected $title = '订单';
    protected function grid()
    {
        return Grid::make(new Order(['user','rec','business','commodity']), function (Grid $grid) {

            $grid->model()->orderBy('id','desc');
            $grid->fixColumns(2, -1);
            $grid->column('id', __('Id'));
            $grid->column('order_no', __('订单号'));
            $grid->column('commodity.name',__('名称'));
            $grid->column('type',__('订单类型'))->display(function ($type) {
                return $type == 0?'盲盒':($type == 1?'卡卷':($type == 2?'抽盲盒':($type == 3?'充值':'--')));
            });
            $grid->column('user.user_name', __('用户姓名'));
            $grid->column('user.phone', __('用户电话'));
            $grid->column('user.user_name', __('推荐人姓名'));
            $grid->column('user.phone', __('推荐人电话'));
            $grid->column('status',__('订单状态'))->display(function ($status) {
                return $status == 0?'待支付':($status==1?'已支付':($status==2?'已取消':($status == 3?'已退款':'--')));
            });
            $grid->column('pay_type',__('支付方式'))->display(function ($pay_type) {
                return $pay_type==1?'微信':($pay_type==0?'余额':'--');
            });
            $grid->column('pay_time',__('支付时间'));
            $grid->column('price',__('支付价格'));
            $grid->column('created_at', __('下单时间'));
            $grid->filter(function($filter){

                // 在这里添加字段过滤器
                $filter->equal('ordernum','订单号');
                $filter->like('user.name','用户姓名');
                $filter->like('user.phone','用户电话');
                $filter->equal('status','订单状态')->select([0=>'待支付',1=>'已支付',2=>'已取消',3=>'已退款']);
                $filter->between('pay_time', '支付时间')->datetime();
                $filter->between('created_at', '下单时间')->datetime();
            });
            $grid->disableActions();
            $grid->disableEditButton();
            $grid->disableRowSelector();
            $grid->disableViewButton();
            $grid->disableDeleteButton();
            $grid->disableCreateButton();

            $grid->header(function ($collection) use ($grid) {
                $query = \App\Models\Order::query();


                // 查出统计数据
                $count = $query->count();

                $sum = $query->sum('price');

                // 拿到表格筛选 where 条件数组进行遍历
                $grid->model()->getQueries()->unique()->each(function ($value) use (&$query) {
                    if (in_array($value['method'], ['paginate', 'get', 'orderBy', 'orderByDesc'], true)) {
                        return;
                    }

                    $query = call_user_func_array([$query, $value['method']], $value['arguments'] ?? []);
                });

                $select_count = $query->count();
                $select_sum = $query->sum('price');

                $str = "<p style='color:red;font-size:20px;margin-top:20px'>订单总数为:".$count."单--订单总金额:".$sum."元</p>";
                $str .= "<p style='color:red;font-size:20px;margin-top:20px'>当前订单数为:".$select_count."单--当前订单金额:".$select_sum."元</p>";
                return $str;
            });
        });
    }

}
