<?php

namespace App\Models;

use Illuminate\Support\Carbon;
use App\Models\ModelAbstract;
use Dcat\Admin\Traits\HasDateTimeFormatter;
/**
 * Class Banner
 * @package App\Models
 * @property string id
 * @property Carbon created_at
 * @property Carbon updated_at
 * @property Carbon deleted_at
 */
class Usergift extends ModelAbstract {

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
    protected $table = "blind_user_gift";

    public function user()
    {
        return $this->belongsTo(User::class,'user_id');
    }

    public function gift()
    {
        return $this->belongsTo(Blindgift::class,'gift_id');
    }

}
