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
class Commission extends ModelAbstract {

    use HasDateTimeFormatter;
    protected $table = "blind_commission";
    public function user()
    {
        return $this->belongsTo(User::class,'user_id');
    }
}
