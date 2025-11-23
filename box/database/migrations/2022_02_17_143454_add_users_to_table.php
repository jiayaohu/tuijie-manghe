<?php

use Illuminate\Database\Migrations\Migration;
use Illuminate\Database\Schema\Blueprint;
use Illuminate\Support\Facades\Schema;

class AddUsersToTable extends Migration
{
    /**
     * Run the migrations.
     *
     * @return void
     */
    public function up()
    {
        Schema::table('users', function (Blueprint $table) {
            $table->string('openid')->default('')->comment('openid');
            $table->string('erweima')->default('')->comment('小程序码');
            $table->string('session_key', 128)->default('')->comment('微信小程序sessionkey');
            $table->string('api_token')->default('')->comment('令牌')->unique();
            $table->string('phone')->default('')->comment('手机号');
            $table->string('img')->default('')->comment('头像');
            $table->tinyInteger('sex')->default(1)->comment('性别1男2女');
            $table->tinyInteger('type')->default(0)->comment('身份类型0不是会员1是会员');
            $table->integer('apply_id')->default(0)->comment('申请表ID');
        });
    }

    /**
     * Reverse the migrations.
     *
     * @return void
     */
    public function down()
    {
        Schema::table('users', function (Blueprint $table) {
            //
        });
    }
}
