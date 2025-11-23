package com.qianchao.common.core.domain.model.map;

import com.google.gson.annotations.SerializedName;
import lombok.Data;

@Data
public class MapLatLog {

    private int status;
    private int total;
    private Result[] result;

}
@Data
class Result {
    private Properties properties;

}
@Data
class Properties {
    private String name;
    private String country;
    private String province;
    private String county;
    private String street;
    private String address;
    private String label;
    private double distance;
    private String postalcode;
    @SerializedName("country_id")
    private String countryId;
    @SerializedName("province_id")
    private String provinceId;
    @SerializedName("county_id")
    private String countyId;

}