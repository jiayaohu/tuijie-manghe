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
class Order extends ModelAbstract {

    use HasDateTimeFormatter;
    protected $table = "blind_order";


    public function user()
    {
        return $this->belongsTo(User::class,'user_id');
    }

    public function rec()
    {
        return $this->belongsTo(User::class,'rec_id');
    }

    public function business()
    {
        return $this->belongsTo(Business::class,'bus_id');
    }
    public function commodity()
    {
        return $this->belongsTo(Commodity::class,'comm_id');
    }

}
