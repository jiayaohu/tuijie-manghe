<?php

use Illuminate\Database\Migrations\Migration;
use Illuminate\Database\Schema\Blueprint;
use Illuminate\Support\Facades\Schema;

class CreateBaoxiaoTable extends Migration
{
    /**
     * Run the migrations.
     *
     * @return void
     */
    public function up()
    {
        Schema::create('baoxiao', function (Blueprint $table) {
            $table->id();
            $table->integer('user_id')->default(0)->comment('用户');
            $table->string('company')->default('')->comment('公司');
            $table->string('name')->default('')->comment('联系人姓名');
            $table->string('phone')->default('')->comment('联系人电话');
            $table->decimal('price')->default(0)->comment('金额');
            $table->string('fangshi')->default('')->comment('报销方式');
            $table->string('shijian')->default('')->comment('时间');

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
        Schema::dropIfExists('baoxiao');
    }
}
