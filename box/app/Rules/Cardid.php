<?php

namespace App\Rules;
use Illuminate\Contracts\Validation\Rule;

/**
 * 身份证校验规则
 *
 * @return void
 */
class Cardid implements Rule
{

    /**
     * 错误信息
     *
     * @return void
     */
    protected $message = '身份证格式错误';
    protected $value;
    /**
     * 
     * Create a new rule instance.
     *
     * @return void
     */
    public function __construct($cardid = '')
    {
        $this->value = $cardid;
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
        // 只能是18位
         if (strlen($value) != 18) {
             return false;
         }
         // 取出本体码
         $idcard_base = substr($value, 0, 17);
         // 取出校验码
         $verify_code = substr($value, 17, 1);
         // 加权因子
         $factor = array(7, 9, 10, 5, 8, 4, 2, 1, 6, 3, 7, 9, 10, 5, 8, 4, 2);
         // 校验码对应值
         $verify_code_list = array('1', '0', 'X', '9', '8', '7', '6', '5', '4', '3', '2');
         // 根据前17位计算校验码
         $total = 0;
         for ($i = 0; $i < 17; $i++) {
             $total += substr($idcard_base, $i, 1) * $factor[$i];
         }
         // 取模
         $mod = $total % 11;
         // 比较校验码
         if ($verify_code == $verify_code_list[$mod]) {
             return true;
         } else {
             return false;
         }
    }

    /**
     * Get the validation error message.
     *
     * @return string
     */
    public function message()
    {
        return $this->message;
        
    }
}
