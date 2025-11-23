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
class Business extends ModelAbstract {

    use HasDateTimeFormatter;
    const STATUS_ZERO = 0;
    const STATUS_ING = 1;
    const AUTH_STATUS_ZERO = 0;
    const AUTH_STATUS_ING = 1;

    public static $status_all = [
        self::STATUS_ZERO,
        self::STATUS_ING,
    ];
    public static $auth_status_all = [
        self::AUTH_STATUS_ZERO,
        self::AUTH_STATUS_ING,
    ];
    public static $status_maps = [
        self::STATUS_ZERO => '启用',
        self::STATUS_ING => '禁用',
    ];
    public static $auth_status_maps = [
        self::AUTH_STATUS_ZERO => '同意',
        self::AUTH_STATUS_ING => '拒绝',
    ];

    protected $table = "blind_business";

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
    public function rec()
    {

        return $this->belongsTo(User::class,'rec_id');
    }

    public function rele()
    {
        return $this->belongsTo(Shop::class,'rele_id');
    }

    public function setImgAttribute($img)
    {

        if (is_array($img)) {
            $this->attributes['img'] = implode(',',$img);
        }
    }

    public function getImgAttribute($img)
    {
        return explode(',',$img);
    }
}
