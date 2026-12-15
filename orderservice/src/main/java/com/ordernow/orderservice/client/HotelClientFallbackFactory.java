package com.ordernow.orderservice.client;

import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

import com.ordernow.orderservice.exception.DownstreamServiceUnavailableException;
import com.ordernow.orderservice.exception.ResourceNotFoundException;

import feign.FeignException;

@Component
public class HotelClientFallbackFactory implements FallbackFactory<HotelClient> {

    @Override
    public HotelClient create(Throwable cause) {

        return id -> {

            if (cause instanceof FeignException.NotFound) {
                throw new ResourceNotFoundException(
                        "Hotel not found with id: " + id);
            }

            throw new DownstreamServiceUnavailableException(
                    "Hotel Service is currently unavailable. Please try again later.",
                    cause);
        };
    }
}