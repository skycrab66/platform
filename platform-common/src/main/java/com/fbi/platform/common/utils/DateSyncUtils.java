package com.fbi.platform.common.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 日期类(多线程同步)
 * */
public abstract class DateSyncUtils {

    /**
     * 获取 yyyy-MM-dd-HH:mm:ss
     */
    public static final SimpleDateFormat YYYYMMDDHHMMSS = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /**
     * 获取 yyyy-MM-dd-HH:mm:ss
     */
    public static final SimpleDateFormat YYYYMMDDHHMM = new SimpleDateFormat("yyyy-MM-dd HH:mm");


    /**
     * 获取 yyyy-MM-dd
     */
    public static final SimpleDateFormat YYYYMMDD = new SimpleDateFormat("yyyy-MM-dd");

    /**
     * 获取 HH:mm:ss
     * */
    public static final SimpleDateFormat HHMMSS = new SimpleDateFormat("HH:mm:ss");

    /**
     * 格式化字符串
     * */
    public static String formatDate(Date date,SimpleDateFormat sdf)throws ParseException{
        synchronized(sdf){
            return sdf.format(date);
        }
    }

    /**
     * 格式化Date
     * */
    public static Date parse(String strDate,SimpleDateFormat sdf) throws ParseException{
        synchronized(sdf){
            return sdf.parse(strDate);
        }
    }

}
