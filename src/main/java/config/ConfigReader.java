package config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static final String CONFIG_FILE = "config.properties";
    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream(CONFIG_FILE)){
            if(input == null){
                throw new RuntimeException("Файл конфигурации не найден: " + CONFIG_FILE);
            }
            PROPERTIES.load(input);
            } catch (IOException e) {
                throw new RuntimeException("Ошибка чтения файла конфигурации " + CONFIG_FILE, e);
            }
        }
    public static String getBaseUrl(){
        return getRequiredProperty("base.url");
    }

    public static int getTimeout(){
        return Integer.parseInt("timeout");
    }

    public static boolean isLoggingEnabled() {
        return Boolean.parseBoolean(getRequiredProperty("logging.enabled"));
    }

    private static String getRequiredProperty(String key) {
        String value = PROPERTIES.getProperty(key);
        if (value == null || value.isBlank()) {
            throw new RuntimeException("Отсутствует обязательный параметр в конфиге " + key);
        }
        return value;
    }

}
