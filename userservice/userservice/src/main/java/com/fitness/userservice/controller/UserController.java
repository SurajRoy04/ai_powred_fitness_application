package com.fitness.userservice.controller;

import com.fitness.userservice.dto.RegisterRequest;
import com.fitness.userservice.dto.UserResponse;
import com.fitness.userservice.service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@AllArgsConstructor
public class UserController {
    private UserService userService;
    @GetMapping("/{UserId}")
    public ResponseEntity<UserResponse> getUserProfile(@PathVariable String UserId){
        return ResponseEntity.ok(userService.getUserProfile(UserId));
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterRequest request){
        return ResponseEntity.ok(userService.register(request));
    }
    @GetMapping("/{UserId}/validate")
    public ResponseEntity<Boolean> validateUser(@PathVariable String UserId){
        return ResponseEntity.ok(userService.existByUserId(UserId));
    }
}
