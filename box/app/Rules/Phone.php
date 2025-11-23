<?php

namespace App\Rules;
use Illuminate\Contracts\Validation\Rule;

/**
 * 手机校验规则
 *
 * @return void
 */
class Phone implements Rule
{

    /**
     * 错误信息
     *
     * @return void
     */
    protected $message = '手机格式错误';
    protected $value;
    /**
     * 
     * Create a new rule instance.
     *
     * @return void
     */
    public function __construct($mobile = '')
    {
        $this->value = $mobile;
    }

    /**
     * Determine if the validation rule passes.
     *
     * @param  string  $attribute
     * @param  mixed  $value
     * @return bool
     */
    public function passes($attribute, $value)
    {
       if($this->value){
            $value = $this->value;
       }

       if(!is_string($value) && !is_numeric($value)){

            return false;

       }

        $pattern = '/^1[3456789]{1}\d{9}$/';
        $res = preg_match($pattern, $value);
        
        return $res;
    }

    /**
     * Get the validation error message.
     *
     * @return string
     */
    public function message()
    {
        return $this->message;
        //如果您想要从您的翻译文件中获取错误信息，您可以在您的 message 中使用 trans 助手方法：
        return trans('validation.mobile');
    }
}
