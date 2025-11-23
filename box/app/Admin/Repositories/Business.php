<?php

namespace App\Admin\Repositories;

use App\Models\Business as Model;
use Dcat\Admin\Repositories\EloquentRepository;

class Business extends EloquentRepository
{
    /**
     * Model.
     *
     * @var string
     */
    protected $eloquentClass = Model::class;
}
