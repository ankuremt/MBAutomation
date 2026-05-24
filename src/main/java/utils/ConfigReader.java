package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;


public class ConfigReader {
    private static Properties properties = new Properties();

    // Load config.properties from classpath
    static {
        loadProperties("config/Config.properties");
    }

    public static void loadProperties(String fileName) {
        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream(fileName)) {
            if (input == null) {
                throw new RuntimeException("Config file not found: " + fileName);
            }
            properties.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config file: " + fileName, e);
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}
/*
public class ConfigReader {
    private static Properties properties = new Properties();

    public static void loadProperties(String filePath) {
        try (FileInputStream fis = new FileInputStream(filePath)) {
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config file: " + filePath);
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}

*/
