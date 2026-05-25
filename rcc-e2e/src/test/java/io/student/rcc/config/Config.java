package io.student.rcc.config;

public interface Config {

    static Config getInstance() {
        return LocalConfig.INSTANCE;
    }

    String frontUrl();
    String registerUrl();
    String loginUrl();
    String userJdbcUrl();
    String dbUsername();
    String dbPassword();
}