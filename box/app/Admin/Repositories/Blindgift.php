<?php

namespace App\Admin\Repositories;

use App\Models\Blindgift as Model;
use Dcat\Admin\Repositories\EloquentRepository;

class Blindgift extends EloquentRepository
{
    /**
     * Model.
     *
     * @var string
     */
    protected $eloquentClass = Model::class;
}
