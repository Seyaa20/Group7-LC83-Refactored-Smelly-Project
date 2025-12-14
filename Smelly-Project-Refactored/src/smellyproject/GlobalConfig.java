package smellyproject;

public final class GlobalConfig {

    private static String dbUrl;
    private static String environment;

    public static void init(String env, String url) {
        environment = env;
        dbUrl = url;
    }

    public static String getDbUrl() {
        return dbUrl;
    }

    public static String getEnvironment() {
        return environment;
    }
}