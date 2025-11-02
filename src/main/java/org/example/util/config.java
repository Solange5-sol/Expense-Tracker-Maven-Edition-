package org.example.util;

import java.io.InputStream;
import java.util.Properties;

public class config
{
    private static final Properties prop = new Properties();
    static
    {
        try( InputStream in =config.class.getClassLoader().getResourceAsStream("config.properties") )
        {
            if (in==null)
            {
                throw new RuntimeException("config.properties resource not found!");
            }
            prop.load(in);
    }
        catch(Exception e)
        {
            throw new RuntimeException("Failed to load config.properties!",e.getCause());
        }
    }
    public static String get(String key){
        return prop.getProperty(key);
    }
}
