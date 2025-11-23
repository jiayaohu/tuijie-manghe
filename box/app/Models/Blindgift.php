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
class Blindgift extends ModelAbstract {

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
    protected $table = "blind_gift";


}
