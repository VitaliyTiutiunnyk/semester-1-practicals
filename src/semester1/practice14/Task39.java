package semester1.practice14;

import java.util.EnumMap;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

public class Task39 {
    enum Environment { DEV, STAGE, PROD }
    public static void run(){
        ConfigHub configHub = new ConfigHub();
        configHub.setConfig(Environment.DEV, "db.host", "localhost");
        configHub.setConfig(Environment.DEV, "db.port", "5432");
        configHub.setConfig(Environment.PROD, "db.host", "prod-server");
        configHub.setConfig(Environment.PROD, "db.port", "5432");
        configHub.setConfig(Environment.STAGE, "app.mode", "stage");
        System.out.println("DEV db.host: " + configHub.getConfig(Environment.DEV, "db.host", "none"));
        System.out.println("PROD db.host: " + configHub.getConfig(Environment.PROD, "db.host", "none"));
        System.out.println("STAGE missing: " + configHub.getConfig(Environment.STAGE, "db.host", "default"));
        Properties devProps = configHub.exportAsProperties(Environment.DEV);
        Properties prodProps = configHub.exportAsProperties(Environment.PROD);
        System.out.println("DEV properties: " + devProps);
        System.out.println("PROD properties: " + prodProps);
    }
    static class ConfigHub {
        private final EnumMap<Environment, ConcurrentHashMap<String, String>> data =
                new EnumMap<>(Environment.class);
        ConfigHub() {
            for (Environment environment : Environment.values()) {
                data.put(environment, new ConcurrentHashMap<>());
            }
        }
        public void setConfig(Environment env, String key, String value) {
            if (env != null && key != null && value != null) {
                data.get(env).put(key, value);
            }
        }
        public String getConfig(Environment env, String key, String fallback) {
            if (env == null || key == null) {
                return fallback;
            }
            return data.get(env).getOrDefault(key, fallback);
        }
        public Properties exportAsProperties(Environment env) {
            Properties properties = new Properties();
            properties.putAll(data.get(env));
            return properties;
        }
    }
}
