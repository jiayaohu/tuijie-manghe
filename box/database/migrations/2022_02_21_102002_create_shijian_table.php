<?php

use Illuminate\Database\Migrations\Migration;
use Illuminate\Database\Schema\Blueprint;
use Illuminate\Support\Facades\Schema;

class CreateShijianTable extends Migration
{
    /**
     * Run the migrations.
     *
     * @return void
     */
    public function up()
    {
        Schema::create('shijian', function (Blueprint $table) {
            $table->id();
            $table->tinyInteger('type')->default(1)->comment('类型');
            $table->tinyInteger('start')->default(0)->comment('开始时间');
            $table->tinyInteger('end')->default(0)->comment('结束时间');
            $table->tinyInteger('status')->default(1)->comment('状态');
            $table->integer('num')->default(0)->comment('可预约数量');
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
        Schema::dropIfExists('shijian');
    }
}
