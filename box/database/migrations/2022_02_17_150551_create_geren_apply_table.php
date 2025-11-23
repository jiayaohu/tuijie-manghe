<?php

use Illuminate\Database\Migrations\Migration;
use Illuminate\Database\Schema\Blueprint;
use Illuminate\Support\Facades\Schema;

class CreateGerenApplyTable extends Migration
{
    /**
     * Run the migrations.
     *
     * @return void
     */
    public function up()
    {
        Schema::create('geren_apply', function (Blueprint $table) {
            $table->id();
            $table->integer('user_id')->default(0)->comment('用户ID');
            $table->string('gonghui')->default('')->comment('工会');
            $table->string('danwei')->default('')->comment('单位');
            $table->string('name')->default('')->comment('姓名');
            $table->string('certificate_type')->default('')->comment('证件类型');
            $table->string('certificate_num')->default('')->comment('证件号码');
            $table->tinyInteger('sex')->default(1)->comment('性别1男2女');
            $table->integer('birthday')->default(0)->comment('生日');
            $table->string('country')->default('')->comment('国家或地区');
            $table->string('live')->default('')->comment('现居住地');
            $table->string('employment_status')->default('')->comment('就业状态');
            $table->string('education')->default('')->comment('学历');
            $table->string('phone')->default('')->comment('手机号');
            $table->string('zzmm')->default('')->comment('政治面貌');
            $table->string('occupation_type')->default('')->comment('职业类型');
            $table->text('images')->comment('图集')->nullable();
            $table->tinyInteger('status')->default(1)->comment('状态1申请2已回复');
            $table->string('content')->default('')->comment('回复内容');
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
        Schema::dropIfExists('geren_apply');
    }
}
