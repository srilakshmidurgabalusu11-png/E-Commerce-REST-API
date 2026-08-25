package com.ecommerce.dto.request;

import jakarta.validation.constraints.Size;

public class UpdateUserRequest {

    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String name;

    @Size(min = 6, max = 50, message = "Password must be between 6 and 50 characters")
    private String password;

    public UpdateUserRequest() {
    }

    public UpdateUserRequest(String name, String password) {
        this.name = name;
        this.password = password;
    }

    public static UpdateUserRequestBuilder builder() {
        return new UpdateUserRequestBuilder();
    }

    public static class UpdateUserRequestBuilder {
        private String name;
        private String password;

        public UpdateUserRequestBuilder name(String name) { this.name = name; return this; }
        public UpdateUserRequestBuilder password(String password) { this.password = password; return this; }

        public UpdateUserRequest build() {
            return new UpdateUserRequest(name, password);
        }
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
