package com.example.bai3_w2.model;

import com.google.gson.annotations.SerializedName;

public class LoginResponse {

    private boolean error;
    private String message;

    @SerializedName("user")
    private User user;

    public boolean isError() {
        return error;
    }

    public String getMessage() {
        return message;
    }

    public User getUser() {
        return user;
    }
}
