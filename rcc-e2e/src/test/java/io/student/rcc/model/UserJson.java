package io.student.rcc.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.UUID;

public record UserJson(
        @JsonProperty("id")
        UUID id,
        @JsonProperty("username")
        String username,
        @JsonProperty("password")
        String password,
        @JsonProperty ("enabled")
        Boolean enabled,
        @JsonProperty ("account_non_expire")
        Boolean account_non_expire,
        @JsonProperty ("account_non_locked")
        Boolean account_non_locked,
        @JsonProperty ("credentials_non_expired")
        Boolean credentials_non_expired) {
}