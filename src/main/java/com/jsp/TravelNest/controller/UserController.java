package com.jsp.TravelNest.controller;

import com.jsp.TravelNest.dto.user.AuthResponse;
import com.jsp.TravelNest.dto.user.UserLogin;
import com.jsp.TravelNest.service.user.UserService;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Data
@NoArgsConstructor
@AllArgsConstructor
@RequestMapping("/user/travel/")
public class UserController {

     private UserService userService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody UserLogin userLogin){
        return ResponseEntity.ok(userService.Login(userLogin));
    }




}
