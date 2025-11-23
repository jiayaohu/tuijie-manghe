<?php

use Illuminate\Database\Migrations\Migration;
use Illuminate\Database\Schema\Blueprint;
use Illuminate\Support\Facades\Schema;

class CreateFengcaiTable extends Migration
{
    /**
     * Run the migrations.
     *
     * @return void
     */
    public function up()
    {
        Schema::create('fengcai', function (Blueprint $table) {
            $table->id();
            $table->tinyInteger('type')->default(1)->comment('类型1会员风采2工会业务');
            $table->integer('classify_id')->default(0)->comment('分类ID');
            $table->string('title')->comment('标题')->default('');
            $table->string('img')->default('')->comment('封面')->nullable();
            $table->text('content')->comment('内容')->nullable();
            $table->integer('look_num')->default(0)->comment('浏览次数');
            $table->tinyInteger('status')->default(1)->comment('状态1正常2下架');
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
        Schema::dropIfExists('fengcai');
    }
}
