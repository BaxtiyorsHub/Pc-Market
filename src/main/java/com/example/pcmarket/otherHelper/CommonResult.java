package com.example.pcmarket.otherHelper;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import org.springframework.http.HttpStatus;

import javax.lang.model.type.NullType;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CommonResultDto<T> {

    private int statusCode;
    private boolean success;
    private String message;
    private String messageRu;
    private String messageEn;
    private T data;
    private Long count;

    public static <T> CommonResultDto<T> ok() {
        CommonResultDto<T> commonResult = new CommonResultDto<>();
        commonResult.setSuccess(true);

        return commonResult;
    }

    public static <T> CommonResultDto<T> ok(final T data) {
        CommonResultDto<T> commonResultDto = new CommonResultDto<>();
        commonResultDto.setSuccess(true);
        commonResultDto.setData(data);

        return commonResultDto;
    }

    public static <T> CommonResultDto<T> ok(final T data, String message) {
        CommonResultDto<T> commonResultDto = new CommonResultDto<>();
        commonResultDto.setSuccess(true);
        commonResultDto.setData(data);
        commonResultDto.setMessage(message);

        return commonResultDto;
    }

    public static <T> CommonResultDto<T> ok(final T data, Long count) {
        CommonResultDto<T> commonResultDto = new CommonResultDto<>();
        commonResultDto.setSuccess(true);
        commonResultDto.setData(data);
        commonResultDto.setCount(count);

        return commonResultDto;
    }

    public static <T> CommonResultDto<T> error(String message, Class<T> clazz) {
        CommonResultDto<T> commonResultDto = new CommonResultDto<>();
        commonResultDto.setSuccess(false);
        commonResultDto.setMessage(message);

        return commonResultDto;
    }

    public static <T> CommonResultDto<T> error(String message, Class<T> clazz, HttpStatus status) {
        CommonResultDto<T> commonResultDto = new CommonResultDto<>();
        commonResultDto.setSuccess(false);
        commonResultDto.setMessage(message);
        commonResultDto.setStatusCode(status.value());

        return commonResultDto;
    }

    public static CommonResultDto<NullType> error(final String message, HttpStatus status) {
        CommonResultDto<NullType> commonResultDto = new CommonResultDto<>();
        commonResultDto.setSuccess(false);
        commonResultDto.setMessage(message);
        commonResultDto.setStatusCode(status.value());

        return commonResultDto;
    }

    public void initErrorMessage(Exception e) {
        String message = e.getMessage() != null ? e.getMessage() : "";
        if (e instanceof InvalidException && messages.containsKey(((InvalidException) e).getCode())) {
            CatalogMessage m = messages.get(((InvalidException) e).getCode());
            this.setMessage(m.getName() + message);
            this.setMessageEn(m.getNameEn() + message);
            this.setMessageRu(m.getNameRu() + message);
        }
    }

}
