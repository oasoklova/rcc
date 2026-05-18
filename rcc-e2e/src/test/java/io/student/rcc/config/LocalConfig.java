package io.student.rcc.config;

enum LocalConfig implements Config {
    INSTANCE;

    @Override
    public String frontUrl() {
        return "http://localhost:3000";
    }

    @Override
    public String registerUrl() {
        return "http://localhost:9000/register";
    }

    @Override
    public String loginUrl() {
        return "http://localhost:9000/login";
    }

    @Override
    public String userJdbcUrl() {
        return "jdbc:mysql://localhost:3306/rococo-auth";
    }

    @Override
    public String dbUsername() {
        return "root";
    }

    @Override
    public String dbPassword() {
        return "secret";
    }
}
