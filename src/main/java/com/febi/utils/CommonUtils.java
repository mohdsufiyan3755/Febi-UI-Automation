package com.febi.utils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

public final class CommonUtils {
    private CommonUtils() {}

    public static String getTimestamp() {
        return new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
    }

    public static String randomString(String prefix) {
        return prefix + new Random().nextInt(10000);
    }
}
