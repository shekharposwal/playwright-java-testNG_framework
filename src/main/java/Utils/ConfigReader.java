package Utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties prop;

    public static void loadConfig() {
        if (prop == null) {
            prop = new Properties();
            try (FileInputStream fis = new FileInputStream("src/test/resouce/config.properties")) {
                prop.load(fis);
            } catch (IOException e) {
                throw new RuntimeException("❌ Failed to load config.properties", e);
            }
        }
    }

//    public static String getProperty(String key) {
//        // Check system property override first
//        return System.getProperty(key, prop.getProperty(key));
//    }

    public static String getProperty(String key) {
        // 1. Check if passed from CLI/System
        String systemValue = System.getProperty(key);
        if (systemValue != null && !systemValue.isEmpty()) {
            return systemValue;
        }

        // 2. Fallback to config.properties
        return prop.getProperty(key);
    }
}
