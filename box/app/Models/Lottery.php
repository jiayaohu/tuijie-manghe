<?php

namespace App\Models;

use Illuminate\Support\Carbon;
use App\Models\ModelAbstract;
use Dcat\Admin\Traits\HasDateTimeFormatter;
/**
 * Class Banner
 * @package App\Models
 * @property string id
 * @property string title
 * @property string img
 * @property integer sort
 * @property integer status
 * @property integer is_jump
 * @property integer article_id
 * @property Carbon created_at
 * @property Carbon updated_at
 * @property Carbon deleted_at
 */
class Lottery extends ModelAbstract {

    use HasDateTimeFormatter;
    const STATUS_ZERO = 0;
    const STATUS_ING = 1;
    public static $status_all = [
        self::STATUS_ING,
        self::STATUS_ZERO,

    ];
    public static $status_maps = [
        self::STATUS_ING => '禁用',
        self::STATUS_ZERO => '启用',

    ];

    protected $table = "blind_lottery_img";

}
