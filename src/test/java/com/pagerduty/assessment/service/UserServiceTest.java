package com.pagerduty.assessment.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pagerduty.assessment.domain.ContactMethod;
import com.pagerduty.assessment.domain.User;
import com.pagerduty.assessment.domain.UserDetailResponse;
import com.pagerduty.assessment.domain.UserResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

import static org.springframework.test.web.client.match.MockRestRequestMatchers.*;
import static org.springframework.test.web.client.response.MockRestResponseCreators.*;

import static org.assertj.core.api.Assertions.assertThat;


import java.util.List;

public class UserServiceTest {
    UserService userService;
    MockRestServiceServer mockServer;
    ObjectMapper objectMapper;
    @BeforeEach
    void setup(){
        objectMapper = new ObjectMapper();
        RestTemplate restTemplate = new RestTemplate();
        mockServer = MockRestServiceServer.createServer(restTemplate);
        userService = new UserService(RestClient.builder(restTemplate),"test-token");
    }

    @Test
    public void testGetUsers() throws JsonProcessingException {
        User[] expectedUsers = {
                new User("id123","Alice", "Wonderland", List.of(new ContactMethod("1", "phone", "", "", "")
                        ,new ContactMethod("2", "email", "", "", ""))),
                new User("id567","Bob", "Builder", List.of(new ContactMethod("1", "phone", "", "", "")
                        ,new ContactMethod("2", "email", "", "", "")))
        };

        UserResponse userResponse = new UserResponse(0,5,false,2, expectedUsers);
        var jsonResponse = objectMapper.writeValueAsString(userResponse);

        mockServer.expect(requestTo("https://api.pagerduty.com/users?limit=2&offset=0"))
                .andExpect(method(HttpMethod.GET))
                .andRespond(withSuccess(jsonResponse, MediaType.APPLICATION_JSON));

        var result = userService.getUsers(2, 0);
        assertThat(result).isNotEmpty();

    }

    @Test
    public void testGetUserDetail() throws JsonProcessingException {
        User expectedUser  = new User("id123","Alice", "Wonderland", List.of(new ContactMethod("1", "phone", "", "", "")
                ,new ContactMethod("2", "email", "", "", "")));

        UserDetailResponse userDetailResponse = new UserDetailResponse(expectedUser);
        var jsonResponse = new ObjectMapper().writeValueAsString(userDetailResponse);

        mockServer.expect(requestTo("https://api.pagerduty.com/users/id123"))
                .andExpect(method(HttpMethod.GET))
                .andRespond(withSuccess(jsonResponse, MediaType.APPLICATION_JSON));

        User result =  userService.getUserDetail("id123");
        assertThat(result.id()).isEqualTo(expectedUser.id());
        assertThat(result.name()).isEqualTo(expectedUser.name());

    }
}
