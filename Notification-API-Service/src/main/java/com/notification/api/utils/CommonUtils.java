package com.notification.api.utils;

import com.notification.api.model.context.NotificationContext;
import com.notification.api.model.context.NotificationContextHolder;
import org.springframework.util.ObjectUtils;

import java.util.Calendar;
import java.util.UUID;

public final class CommonUtils {

    private static final Calendar calender=Calendar.getInstance();

    public static long getCurrentTimeStamp(){
        return calender.getTimeInMillis();
    }

    public static boolean isNotEmpty(final Object input){
        return !ObjectUtils.isEmpty(input);
    }

    public static boolean isEmpty(final Object input){
        return ObjectUtils.isEmpty(input);
    }

    public static UUID generateUUID(){
        return UUID.randomUUID();
    }

    public static String getCurrentTenantId(){
        return NotificationContextHolder.getContext().tenantId();
    }


}
