<?php

namespace App\Models;

use Illuminate\Support\Carbon;
use App\Models\ModelAbstract;
use Dcat\Admin\Traits\HasDateTimeFormatter;
/**
 * Class User
 * @package App\Models
 * @property string id
 * @property string name
 * @property Carbon created_at
 * @property Carbon updated_at
 * @property string openid
 * @property string erweima
 * @property string session_key
 * @property string api_token
 * @property string phone
 * @property string img
 * @property integer sex
 * @property integer type
 * @property integer apply_id
 */
class User extends ModelAbstract {

    use HasDateTimeFormatter;

    const TYPE_ZERO = 0;
    const TYPE_ONE = 1;
    const TYPE_TOW = 2;
    public static $sex_all = [
        self::TYPE_ZERO,
        self::TYPE_ONE,
        self::TYPE_TOW
    ];
    public static $sex_maps = [
        self::TYPE_ZERO => '未知',
        self::TYPE_ONE => '男',
        self::TYPE_TOW => '女'
    ];
    const STATUS_ZERO = 0;
    const STATUS_ONE = 1;
    const STATUS_TOW = 2;
    public static $status_all = [
        self::STATUS_ZERO,
        self::STATUS_ONE,
        self::STATUS_TOW
    ];
    public static $status_maps = [
        self::STATUS_ZERO => '未知',
        self::STATUS_ONE => '在职',
        self::STATUS_TOW => '离职'
    ];
    protected $table = "blind_user";

    public function setShImgAttribute($shimg)
    {

        if (is_array($shimg)) {
            $this->attributes['sh_img'] = !empty($shimg)?json_encode($shimg):'';
        }
    }

    public function getShImgAttribute($shimg)
    {
        return json_decode($shimg, true);
    }
    public function rec()
    {
        return $this->belongsTo(User::class,'rec_id');
    }
}
