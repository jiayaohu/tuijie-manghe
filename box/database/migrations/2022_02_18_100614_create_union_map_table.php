<?php

use Illuminate\Database\Migrations\Migration;
use Illuminate\Database\Schema\Blueprint;
use Illuminate\Support\Facades\Schema;

class CreateUnionMapTable extends Migration
{
    /**
     * Run the migrations.
     *
     * @return void
     */
    public function up()
    {
        Schema::create('union_map', function (Blueprint $table) {
            $table->id();
            $table->string('title')->default('')->comment('标题');
            $table->string('province_id')->default('')->comment('省');
            $table->string('city_id')->default('')->comment('市');
            $table->string('district_id')->default('')->comment('区');
            $table->string('address',1000)->default('')->comment('详细地址');
            $table->string('long')->default('')->comment('经度');
            $table->string('lat')->default('')->comment('纬度');
            $table->timestamps();
        });
    }

    /**
     * Reverse the migrations.
     *
     * @return void
     */
    public function down()
    {
        Schema::dropIfExists('union_map');
    }
}
