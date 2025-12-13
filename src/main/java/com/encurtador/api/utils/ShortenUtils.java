package com.encurtador.api.utils;

public class ShortenUtils {
    private static final String BASE62_CHARS = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

    public static String shortenUrl(Long id) {
        if (id == 0) return String.valueOf(BASE62_CHARS.charAt(0));

        StringBuilder sb = new StringBuilder();

        while (id > 0) {
            int resto = (int) (id % 62);
            sb.append(BASE62_CHARS.charAt(resto));
            id = id / 62;
        }

        return sb.reverse().toString();
    }
}
