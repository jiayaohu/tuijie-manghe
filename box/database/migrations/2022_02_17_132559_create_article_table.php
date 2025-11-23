<?php

use Illuminate\Database\Migrations\Migration;
use Illuminate\Database\Schema\Blueprint;
use Illuminate\Support\Facades\Schema;

class CreateArticleTable extends Migration
{
    /**
     * Run the migrations.
     *
     * @return void
     */
    public function up()
    {
        Schema::create('article', function (Blueprint $table) {
            $table->id();

            $table->string('title')->default('')->comment('标题');
            $table->string('img')->default('')->comment('图片')->nullable();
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
        Schema::dropIfExists('article');
    }
}
