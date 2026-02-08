package com.api.automation.config;

import java.io.InputStream;
import java.util.Properties;

public class ConfigLoader {

    private static Properties props = new Properties();

    static {
        try {
            InputStream input =
                    ConfigLoader.class.getClassLoader()
                            .getResourceAsStream("config.properties");
            props.load(input);
        } catch(Exception e){
            throw new RuntimeException(e);
        }
    }

    public static String baseUrl(){
        return props.getProperty("base.url");
    }
}

