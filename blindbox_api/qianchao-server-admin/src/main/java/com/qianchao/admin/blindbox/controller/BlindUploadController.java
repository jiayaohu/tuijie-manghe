package com.qianchao.admin.blindbox.controller;

import com.qianchao.common.core.domain.R;
import com.qianchao.common.utils.ObsUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * @author JiaYaChao
 * @desc
 * @time 2023-11-01 14:54
 */
@RestController
@RequestMapping("/api/common")
public class BlindUploadController {
    @PostMapping("/upload")
    public R uploadFile(MultipartFile file) {
        try {
            return R.ok(ObsUtils.uploadFile(file));
        } catch (IOException e) {

        }
        return R.fail();
    }
}
