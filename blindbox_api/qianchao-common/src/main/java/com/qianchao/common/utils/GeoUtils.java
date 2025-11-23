package com.qianchao.common.utils;

import org.gavaghan.geodesy.Ellipsoid;
import org.gavaghan.geodesy.GeodeticCalculator;
import org.gavaghan.geodesy.GeodeticCurve;
import org.gavaghan.geodesy.GlobalCoordinates;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * @Description 获取经纬度之间的距离
 */
public class GeoUtils {

    /**
     * @param lat1 传入的经度
     * @param lng1 传入的纬度
     * @param lat2 设置的经度
     * @param lng2 设置的纬度
     * @return
     */
    public static BigDecimal getDistance(double lat1, double lng1, double lat2, double lng2) {
        GlobalCoordinates source = new GlobalCoordinates(lat1, lng1);
        GlobalCoordinates target = new GlobalCoordinates(lat2, lng2);
        GeodeticCurve geoCurve = new GeodeticCalculator().calculateGeodeticCurve(Ellipsoid.Sphere, source, target);
        double distance = geoCurve.getEllipsoidalDistance();
        BigDecimal distanceBig = new BigDecimal(distance).setScale(2, RoundingMode.UP);
        // 将距离从米转换为千米，然后再次使用 setScale 方法将小数点后的位数设置为 2，并采用向上舍入。
        return distanceBig.multiply(new BigDecimal("0.001")).setScale(2, RoundingMode.UP);
    }
}
