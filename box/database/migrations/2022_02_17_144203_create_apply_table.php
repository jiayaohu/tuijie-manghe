<?php

use Illuminate\Database\Migrations\Migration;
use Illuminate\Database\Schema\Blueprint;
use Illuminate\Support\Facades\Schema;

class CreateApplyTable extends Migration
{
    /**
     * Run the migrations.
     *
     * @return void
     */
    public function up()
    {
        Schema::create('apply', function (Blueprint $table) {
            $table->id();
            $table->integer('user_id')->default(0)->comment('用户ID');
            $table->string('name')->default('')->comment('姓名');
            $table->string('company')->default('')->comment('公司');
            $table->string('jingka')->default('')->comment('京卡');
            $table->string('id_card')->default('')->comment('身份证号');
            $table->string('phone')->default('phone')->comment('手机号');
            $table->tinyInteger('status')->default(1)->comment('状态1申请2通过3拒绝');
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
        Schema::dropIfExists('apply');
    }
}
