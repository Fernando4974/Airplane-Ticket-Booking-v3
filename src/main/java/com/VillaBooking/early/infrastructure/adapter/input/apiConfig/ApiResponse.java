package com.VillaBooking.early.infrastructure.adapter.input.apiConfig;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor @NoArgsConstructor
public class ApiResponse<T> {
    private T data;
    private int status;
    private  String message;
}
