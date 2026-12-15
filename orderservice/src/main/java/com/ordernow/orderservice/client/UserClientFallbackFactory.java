package com.ordernow.orderservice.client;

import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

import com.ordernow.orderservice.exception.DownstreamServiceUnavailableException;
import com.ordernow.orderservice.exception.ResourceNotFoundException;

import feign.FeignException;

@Component
public class UserClientFallbackFactory implements FallbackFactory<UserClient> {

    @Override
    public UserClient create(Throwable cause) {

        return id -> {

            if (cause instanceof FeignException.NotFound) {
                throw new ResourceNotFoundException(
                        "User not found with id: " + id);
            }

            throw new DownstreamServiceUnavailableException(
                    "User Service is currently unavailable. Please try again later.",
                    cause);
        };
    }
}