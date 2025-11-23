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
 * @property integer sex
 * @property integer audit_status
 * @property integer is_jump
 * @property integer article_id
 * @property Carbon created_at
 * @property Carbon updated_at
 * @property Carbon deleted_at
 */
class Commodity extends ModelAbstract {

    use HasDateTimeFormatter;
    const STATUS_ZERO = 0;
    const STATUS_ING = 1;
    const TYPE_ZERO = 0;
    const TYPE_ING = 1;
    const SEX_ZERO = 0;
    const SEX_ING = 1;
    const SEX_TWO = 2;
    const AUDIT_STATUS_ZERO = 0;
    const AUDIT_STATUS_ING = 1;
    const AUDIT_STATUS_TWO = 2;

    public static $status_all = [
        self::STATUS_ZERO,
        self::STATUS_ING,
    ];
    public static $type_all = [
        self::TYPE_ZERO,
        self::TYPE_ING,
    ];
    public static $sex_all = [
        self::SEX_ZERO,
        self::SEX_ING,
        self::SEX_TWO,
    ];
    public static $atdit_status_all = [
        self::AUDIT_STATUS_ZERO,
        self::AUDIT_STATUS_ING,
        self::AUDIT_STATUS_TWO
    ];
    public static $status_maps = [
        self::STATUS_ZERO => '启用',
        self::STATUS_ING => '禁用',

    ];
    public static $type_maps = [
        self::TYPE_ZERO => '盲盒',
        self::TYPE_ING => '卡卷',
    ];
    public static $sex_maps = [
        self::SEX_ZERO => '不限',
        self::SEX_ING => '男',
        self::SEX_ING => '女',
    ];
    public static $audit_status_maps = [
        self::AUDIT_STATUS_ZERO => '未审核',
        self::AUDIT_STATUS_ING => '同意',
        self::AUDIT_STATUS_TWO => '拒绝',
    ];

    protected $table = "blind_commodity";

    public function business()
    {
        return $this->belongsTo(Business::class,'bus_id');
    }
    public function type()
    {
        return $this->belongsTo(Type::class,'type_id');
    }

    public function rele()
    {
        return $this->belongsTo(Shop::class,'rele_id');
    }
    public function setCoverImgAttribute($cover_img)
    {

        if (is_array($cover_img)) {
            $this->attributes['cover_img'] = implode(',',$cover_img);
        }
    }

    public function getCoverImgAttribute($cover_img)
    {
        return explode(',',$cover_img);
    }


    public function setDetailImgAttribute($detail_img)
    {

        if (is_array($detail_img)) {
            $this->attributes['detail_img'] = implode(',',$detail_img);
        }
    }

    public function getDetailImgAttribute($detail_img)
    {
        return explode(',',$detail_img);
    }


}
