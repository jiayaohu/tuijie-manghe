<?php

namespace App\Admin\Repositories;

use App\Models\Agreements as Model;
use Dcat\Admin\Repositories\EloquentRepository;

class Agreements extends EloquentRepository
{
    /**
     * Model.
     *
     * @var string
     */
    protected $eloquentClass = Model::class;
}
