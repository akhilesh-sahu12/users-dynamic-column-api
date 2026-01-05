package com.akhilesh.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ApiResponse<T> {
    private T data;
    private Meta meta;

    @Getter
    @AllArgsConstructor
    public static class Meta {
        private int limit;
        private int offset;
    }
}
