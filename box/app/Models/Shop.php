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
class Shop extends ModelAbstract {

    use HasDateTimeFormatter;
    const STATUS_ZERO = 0;
    const STATUS_ING = 1;

    public static $status_all = [
        self::STATUS_ZERO,
        self::STATUS_ING,
    ];
    public static $status_maps = [
        self::STATUS_ZERO => '启用',
        self::STATUS_ING => '禁用',
    ];

    protected $table = "blind_shop";

    public function province()
    {
        return $this->belongsTo(City::class,'province_id');
    }
    public function city()
    {
        return $this->belongsTo(City::class,'city_id');
    }
    public function area()
    {
        return $this->belongsTo(City::class,'area_id');
    }
}
