package com.example.userservice.utils;

import lombok.Data;

@Data
public class JsonData<T> {
    private int code;
    private String message;
    private T data;

    private JsonData(int code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public static <T> JsonData<T> buildSuccess(T data) {
        return new JsonData<>(0, "success", data);
    }

    public static JsonData buildError(String message) {
        return new JsonData<>(-1, message, null);
    }

    public static <T> JsonData<T> buildCodeAndMessage(int code, String message,T data) {
        return new JsonData<>(code, message, data);
    }
}
