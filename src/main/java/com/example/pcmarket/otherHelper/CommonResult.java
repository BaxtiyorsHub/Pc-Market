package com.example.pcmarket.otherHelper;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import javax.lang.model.type.NullType;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CommonResult<T> {

    private boolean success;
    private String message;
    private T data;
    private Long count;

    public static <T> ResponseEntity<CommonResult<T>> ok(String message, HttpStatus created) {
        CommonResult<T> commonResult = new CommonResult<>();
        commonResult.setSuccess(true);
        commonResult.setMessage(message);

        return ResponseEntity.status(created).body(commonResult);
    }

    public static <T> ResponseEntity<CommonResult<T>> ok(final T data) {
        CommonResult<T> commonResult = new CommonResult<>();
        commonResult.setSuccess(true);
        commonResult.setData(data);

        return ResponseEntity.ok(commonResult);
    }

    public static <T> ResponseEntity<CommonResult<T>> ok(final T data, Long count) {
        CommonResult<T> commonResult = new CommonResult<>();
        commonResult.setSuccess(true);
        commonResult.setData(data);
        commonResult.setCount(count);

        return ResponseEntity.ok(commonResult);
    }

    public static ResponseEntity<CommonResult<NullType>> error(final String message, HttpStatus status) {
        CommonResult<NullType> commonResult = new CommonResult<>();
        commonResult.setSuccess(false);
        commonResult.setMessage(message);

        return ResponseEntity.status(status).body(commonResult);
    }

}
