package com.piotri.devicetracker.dto.mapper;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class CursorMapper {

    public static String decode(String cursor) {
        return new String(Base64.getUrlDecoder().decode(cursor), StandardCharsets.UTF_8);
    }

    public static String encode(String cursor) {
        return Base64.getUrlEncoder().encodeToString(cursor.getBytes(StandardCharsets.UTF_8));
    }
}
