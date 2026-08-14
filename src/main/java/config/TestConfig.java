package config;

public final class TestConfig {

    public static final String BASE_WEB_URL = System.getProperty("base.web.url", "TODO_REAL_WEB_URL");
    public static final String BASE_API_URL = System.getProperty("base.api.url", "TODO_REAL_API_URL");

    private TestConfig() {
    }
}
