package com.microservices.userservices.external.service;

import com.microservices.userservices.external.model.Ratings;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "ratingservice")
public interface RatingClient {

    @GetMapping("/api/ratings/user/{userId}")
    List<Ratings> getRatingsByUserId(@PathVariable("userId") String userId);
}
