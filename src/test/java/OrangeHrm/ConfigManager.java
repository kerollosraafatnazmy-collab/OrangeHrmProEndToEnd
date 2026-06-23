package OrangeHrm;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigManager {

    private static Properties properties = new Properties();
    private static String configPath = "src/test/resources/config.properties";

    static {
        try {
            String path = System.getProperty("user.dir") + "/src/test/resources/config.properties";
            FileInputStream file = new FileInputStream(path);
            properties.load(file);
        } catch (IOException e) {
            throw new RuntimeException("config.properties not found!");
        }
    }

    public static String get(String key) {
        return properties.getProperty(key);
    }

    public static String getBaseUrl() {
        return get("base.url");
    }

    public static String getClientId() {
        return get("client.id");
    }

    public static String getRefreshToken() {
        return get("refresh.token");
    }

    public static void updateProperty(String key, String value) {
        try {
            properties.setProperty(key, value);
            String path = System.getProperty("user.dir") + "/src/test/resources/config.properties";
            FileOutputStream output = new FileOutputStream(path);
            properties.store(output, null);
            output.close();
            System.out.println("✅ Config updated: " + key);
        } catch (IOException e) {
            System.out.println("❌ Failed to update config: " + e.getMessage());
        }
    }
}