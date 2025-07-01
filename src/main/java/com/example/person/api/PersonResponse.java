package com.example.person.api;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record PersonResponse(
        @NotNull UUID id,
        @NotNull String name,
        @NotNull Integer age) {
}
