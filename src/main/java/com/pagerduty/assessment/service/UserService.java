package com.pagerduty.assessment.service;

import com.pagerduty.assessment.domain.User;
import com.pagerduty.assessment.domain.UserDetailResponse;
import com.pagerduty.assessment.domain.UserResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Service
public class UserService {


    static final String BASE_URL = "https://api.pagerduty.com";

    private final RestClient restClient;


    @Autowired
    public UserService(RestClient.Builder restClientBuilder,  @Value("${pagerduty.api.token}") String apiToken){
        this.restClient = restClientBuilder.baseUrl(BASE_URL)
                .defaultHeader("Authorization",apiToken)
                .defaultHeader("Accept", "application/json")
                .defaultHeader("Content-Type", "application/json")
                .build();
    }
    public List<User> getUsers(int limit, int offset){
        ResponseEntity<UserResponse> response = restClient.get().uri(uriBuilder ->
                        uriBuilder.path("/users")
                        .queryParam("limit", limit)
                        .queryParam("offset", offset)
                                .build()).retrieve().toEntity(UserResponse.class);
        UserResponse userResponse = response.getBody();
        return userResponse !=null? Arrays.asList(userResponse.users()):Collections.emptyList();
    }

    public User getUserDetail(String id) {
        UserDetailResponse userDetail =  restClient.get().uri("/users/{id}", id)
                .retrieve()
                .toEntity(UserDetailResponse.class).getBody();

        return userDetail!=null?userDetail.user():null;
    }
}
