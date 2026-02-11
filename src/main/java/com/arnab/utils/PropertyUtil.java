package com.arnab.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;


public class PropertyUtil {
    private static Properties properties;

    private PropertyUtil() {
        // prevent object creation
    }

    public static Properties loadProperties() {
        if (properties == null) {
            try {
                FileInputStream fis = new FileInputStream(
                        System.getProperty("user.dir")
                                + "/src/test/resources/config/config.properties");
                properties = new Properties();
                properties.load(fis);
            } catch (IOException e) {
                throw new RuntimeException("Failed to load config.properties", e);
            }
        }
        return properties;
    }

    public static String getProperty(String key) {
        return loadProperties().getProperty(key);
    }

    //  TEMPORARY MAIN METHOD (ONLY FOR LOCAL TEST)
    //    public static void main(String[] args) {
    //        System.out.println("Browser = " + getProperty("browser"));
    //        System.out.println("Base URL = " + getProperty("baseUrl"));
    //    }
}
