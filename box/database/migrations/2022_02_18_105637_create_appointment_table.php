<?php

use Illuminate\Database\Migrations\Migration;
use Illuminate\Database\Schema\Blueprint;
use Illuminate\Support\Facades\Schema;

class CreateAppointmentTable extends Migration
{
    /**
     * Run the migrations.
     *
     * @return void
     */
    public function up()
    {
        Schema::create('appointment', function (Blueprint $table) {
            $table->id();
            $table->integer('user_id')->default(0)->comment('用户');
            $table->string('zhuti')->default('')->comment('主题');
            $table->text('content')->comment('内容')->nullable();
            $table->string('company')->default('')->comment('公司');
            $table->string('name')->default('')->comment('联系人姓名');
            $table->string('phone')->default('')->comment('联系人电话');
            $table->string('shijian')->default('')->comment('时间');
            $table->tinyInteger('type')->default(1)->comment('类型1职工帮扶2法律咨询3劳动调节');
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
        Schema::dropIfExists('appointment');
    }
}
