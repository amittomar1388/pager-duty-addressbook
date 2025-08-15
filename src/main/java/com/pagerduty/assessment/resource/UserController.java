package com.pagerduty.assessment.resource;

import com.pagerduty.assessment.domain.User;
import com.pagerduty.assessment.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserController {
    private final UserService userService;
    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping("/users")
    public List<User> findAllUser(@RequestParam(defaultValue = "50") int limit, @RequestParam(defaultValue = "0")  int offset) {
        return userService.getUsers(limit, offset);
    }

    @GetMapping("/users/{id}")
    public User getUserDetail(@PathVariable String id){
        return userService.getUserDetail(id);
    }
}
