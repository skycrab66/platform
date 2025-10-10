package com.fbi.platform.common.utils;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;

/**
 * Created by yihaibo on 2025/9/08.
 */
public final class DateUtil {

    private DateUtil() {

    }

    public static LocalDate toLocalDate(String dateStr) {
        return toLocalDate(dateStr, DateTimeFormatter.ISO_LOCAL_DATE);
    }


    public static LocalDate toLocalDate(String dateStr, DateTimeFormatter formatter) {
        return LocalDate.from(formatter.parse(dateStr));
    }

    public static Date toDateTime(String dateStr){
        return asDate(toLocalDateTime(dateStr));
    }

    public static LocalDateTime toLocalDateTime(String dateTimeStr) {
        return toLocalDateTime(dateTimeStr, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    public static LocalDateTime toLocalDateTime(String dateTimeStr, DateTimeFormatter formatter) {
        return LocalDateTime.from(formatter.parse(dateTimeStr));
    }

    public static LocalDateTime toLocalDateTime(LocalDate localDate) {
        return localDate.atTime(0, 0, 0, 0);
    }

    /**
     * 返回当天日期 e.g. 2020-02-02
     */
    public static String currentDateStr() {
        LocalDate date = LocalDate.now();
        return date.format(DateTimeFormatter.ISO_LOCAL_DATE);
    }

    public static String currentDateTimeStr() {
        LocalDateTime dateTime = LocalDateTime.now();
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return dateTime.format(dateTimeFormatter);
    }

    public static Date currentDateTime() {
        LocalDateTime dateTime = LocalDateTime.now();
        return asDate(dateTime);
    }

    public static Date currentZeroDate() {
        LocalDateTime localDateTime = LocalDate.now().atTime(0, 0, 0, 0);
        return asDate(localDateTime);
    }

    public static Date asDate(LocalDate localDate) {
        return Date.from(localDate.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant());
    }

    public static Date asDate(LocalDateTime localDateTime) {
        return Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
    }

    public static LocalDate asLocalDate(Date date) {
        return Instant.ofEpochMilli(date.getTime()).atZone(ZoneId.systemDefault()).toLocalDate();
    }

    public static LocalDateTime asLocalDateTime(Date date) {
        return Instant.ofEpochMilli(date.getTime()).atZone(ZoneId.systemDefault()).toLocalDateTime();
    }

    public static String getYesterdayDateStr(){
        return LocalDate.now().minusDays(1).format(DateTimeFormatter.ISO_LOCAL_DATE);
    }


}
