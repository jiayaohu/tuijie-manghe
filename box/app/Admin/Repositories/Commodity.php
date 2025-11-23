<?php

namespace App\Admin\Repositories;

use App\Models\Commodity as Model;
use Dcat\Admin\Repositories\EloquentRepository;

class Commodity extends EloquentRepository
{
    /**
     * Model.
     *
     * @var string
     */
    protected $eloquentClass = Model::class;
}
