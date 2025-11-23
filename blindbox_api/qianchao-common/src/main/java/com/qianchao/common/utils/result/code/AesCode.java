package com.qianchao.common.utils.result.code;

import com.qianchao.common.utils.result.ResultCodeService;
import lombok.Getter;

/**
 * 加密工具类错误信息码
 */
@Getter
public enum AesCode implements ResultCodeService {
    ENCRYPT_ERROR(2101,"信息加密失败",null),
    DECRYPT_ERROR(2102,"信息解密失败",null),
    CREATE_KEY_ERROR(2103,"生成加密秘钥失败",null);


    final int code;
    final String message;
    final String err;

    private AesCode(int code, String message, String err) {
        this.code = code;
        this.message = message;
        this.err = err;
    }
}
