<?php

namespace App\Admin\Actions\Grid;

use App\Admin\Forms\Commissions as Commissionss;
use Dcat\Admin\Widgets\Modal;
use Dcat\Admin\Grid\RowAction;

class Commissions extends RowAction
{
    protected $title = '审核';

    public function render()
    {
        // 实例化表单类并传递自定义参数
        $form = Commissionss::make()->payload(['id' => $this->getKey()]);
        return Modal::make()
            ->lg()
            ->title($this->title)
            ->body($form)
            ->button($this->title);
    }
}
