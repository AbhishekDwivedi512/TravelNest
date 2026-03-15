package com.jsp.TravelNest.service.user;

import com.jsp.TravelNest.dto.user.AuthResponse;
import com.jsp.TravelNest.dto.user.UserLogin;
import com.jsp.TravelNest.entity.Users;
import com.jsp.TravelNest.exception.userException.UserException;
import com.jsp.TravelNest.repository.UserRepository;
import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Data
@Service
@RequiredArgsConstructor
public class UserService implements UserServiceimpl {


    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public AuthResponse Login(UserLogin userLogin) {

        User user = userRepository.findByEmail(userLogin.getEmail())
                .orElseThrow(() -> new UserException("User not found"));

        if (!passwordEncoder.matches(userLogin.getEmail(), userLogin.getPassword()))
        { throw new UserException("UserNotFound");
    }
        return AuthResponse.builder()
                .email(user.getUsername())
                .password(user.getPassword())
                .build();

    }
}
