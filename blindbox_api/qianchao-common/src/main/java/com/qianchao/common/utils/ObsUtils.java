package com.qianchao.common.utils;

import com.obs.services.ObsClient;
import com.obs.services.model.PutObjectResult;
import lombok.Data;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Date;

/**
 * @author JiaYaChao
 * @desc
 * @time 2023-10-19 9:31
 */

@Data
@Component
@ConfigurationProperties(prefix = "huawei.obs")
public class ObsUtils implements InitializingBean {
    private String accessKey;
    private String secretKey;
    private String bucketName;
    private String endPoint;

    private static String accessKeyObs;
    private static String secretKeyObs;
    private static String bucketNameObs;
    private static String endPointObs;

    @Override
    public void afterPropertiesSet() throws Exception {
        accessKeyObs = accessKey;
        secretKeyObs = secretKey;
        bucketNameObs = bucketName;
        endPointObs = endPoint;

    }
    public static ObsClient obsClient() {
        return new ObsClient(accessKeyObs, secretKeyObs, endPointObs);
    }

    public static String uploadFile(MultipartFile file) throws IOException {
        // 拼接文件路径
        String format = DateFormatUtils.format(new Date(), "yyyy/MM/dd");
        String filename = file.getResource().getFilename();
        String filePath = format + "/" + filename;
        PutObjectResult putObjectResult = obsClient().putObject(bucketNameObs, filePath, file.getInputStream());
        return putObjectResult.getObjectKey();
    }


}
