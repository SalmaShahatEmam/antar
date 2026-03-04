package com.anter.anter.util;

import java.util.UUID;

public class ExtractCode {
    public static String getCode(){
        return UUID.randomUUID().toString();
    }
}
