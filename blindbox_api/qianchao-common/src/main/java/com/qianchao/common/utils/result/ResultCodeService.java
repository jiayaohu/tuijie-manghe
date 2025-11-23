package com.qianchao.common.utils.result;

/**
 * @projectName: blindbox
 * @package: com.qianchao.common.utils.result
 * @className: ResultCodeService
 * @author: gechenxu
 * @description:
 * @date: 2023/12/18 09:20
 */

public interface ResultCodeService {
    String getMessage();

    int getCode();
    String getErr();
}
