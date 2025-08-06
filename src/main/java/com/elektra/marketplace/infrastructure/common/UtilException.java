package com.elektra.marketplace.infrastructure.common;

import java.util.List;

import org.springframework.http.HttpStatus;

import com.elektra.marketplace.domain.exception.ExceptionApi;
import com.elektra.marketplace.infrastructure.config.ApplicationConfig;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class UtilException {
    private final ApplicationConfig appConfig;

     public ExceptionApi getNoContentException() {
        return new ExceptionApi(appConfig.getIdApi(),
                appConfig.getMicroserviceName(),
                Constants.INFO_204,
                HttpStatus.NO_CONTENT,
                MessageApi.SUCCESS_NO_CONTENT,
                MessageApi.WARNING_ADVICE,
                MessageApi.SUCCESS_NO_CONTENT);
    }

    public ExceptionApi getBadRequestException() {
        return new ExceptionApi(appConfig.getIdApi(),
                appConfig.getMicroserviceName(),
                Constants.INFO_400,
                HttpStatus.BAD_REQUEST,
                MessageApi.BAD_REQUEST,
                MessageApi.WARNING_ADVICE,
                List.of(MessageApi.BAD_REQUEST));
    }

    public ExceptionApi getNotFoundException() {
        return new ExceptionApi(appConfig.getIdApi(),
                appConfig.getMicroserviceName(),
                Constants.INFO_404,
                HttpStatus.NOT_FOUND,
                MessageApi.NOT_FOUND,
                MessageApi.WARNING_ADVICE,
                List.of(MessageApi.NOT_FOUND));
    }

    public ExceptionApi getServerException() {
        return new ExceptionApi(appConfig.getIdApi(),
                appConfig.getMicroserviceName(),
                Constants.INFO_500,
                HttpStatus.INTERNAL_SERVER_ERROR,
                MessageApi.INTERNAL_SERVER_ERROR,
                MessageApi.WARNING_ADVICE,
                List.of(MessageApi.INTERNAL_SERVER_ERROR));
    }

    public ExceptionApi getNoAuthException() {
        return new ExceptionApi(appConfig.getIdApi(),
                appConfig.getMicroserviceName(),
                Constants.INFO_401,
                HttpStatus.UNAUTHORIZED,
                MessageApi.UNAUTHORIZED,
                MessageApi.WARNING_ADVICE,
                List.of(MessageApi.UNAUTHORIZED));
    }

    public void throwNoContentException() throws ExceptionApi {
        throw getNoContentException();
    }

    public void throwBadRequestException() throws ExceptionApi {
        throw getBadRequestException();
    }

    public void throwNotFoundException() throws ExceptionApi {
        throw getNotFoundException();
    }

    public void throwServerException() throws ExceptionApi {
        throw getServerException();
    }

    public void throwNoAuthException() throws ExceptionApi {
        throw getNoAuthException();
    }
}
