package utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Properties;

public class Configuration {
    private static final Map<String, String> configMap = new HashMap<>();

    public static final String BASE_INSIDER_URL;
    public static final Integer ZOOM_PERCENTAGE;
    public static final Integer DEFAULT_WAIT_TIME;
    public static final Integer MAX_WAIT_TIME;

    static {
        loadFromPropertiesFile();

        BASE_INSIDER_URL = getRequired("base-insider-url");
        ZOOM_PERCENTAGE = Integer.parseInt(getRequired("resolution"));
        DEFAULT_WAIT_TIME = Integer.parseInt(getRequired("default-wait-time"));
        MAX_WAIT_TIME = Integer.parseInt(getRequired("max-wait-time"));
    }

    private static void loadFromPropertiesFile() {
        try (InputStream inputStream = Configuration.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (inputStream == null) {
                throw new RuntimeException("Could not find configuration file.");
            }
            Properties props = new Properties();
            props.load(inputStream);
            for (String name : props.stringPropertyNames()) {
                configMap.put(name, props.getProperty(name));
            }
        } catch (IOException e) {
            throw new RuntimeException("Could not load configuration file", e);
        }
    }

    private static String getRequired(String key) {
        return Optional.ofNullable(configMap.get(key))
                .filter(value -> !value.trim().isEmpty())
                .orElseThrow(() -> new IllegalStateException("Missing required value for key: " + key));
    }
}