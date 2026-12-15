package com.ordernow.orderservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
	    name = "hotelservice",
	    contextId = "hotelClient",
	    url = "${hotel.service.url}",
	    fallbackFactory = HotelClientFallbackFactory.class
	)
public interface HotelClient {

    @GetMapping("/api/v1/hotels/{id}")
    HotelResponse getHotelById(@PathVariable("id") Long id);
}