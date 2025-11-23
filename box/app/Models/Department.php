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
class Department extends ModelAbstract {

    use HasDateTimeFormatter;
    const STATUS_ING = 1;
    const STATUS_DISABLE = 2;
    public static $status_all = [
        self::STATUS_ING,
        self::STATUS_DISABLE,

    ];
    public static $status_maps = [
        self::STATUS_ING => '启用',
        self::STATUS_DISABLE => '禁用',

    ];

    protected $table = "department";
}
