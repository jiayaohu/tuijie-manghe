<?php

namespace App\Admin\Repositories;

use App\Models\Evaluate as Model;
use Dcat\Admin\Repositories\EloquentRepository;

class Evaluate extends EloquentRepository
{
    /**
     * Model.
     *
     * @var string
     */
    protected $eloquentClass = Model::class;
}
