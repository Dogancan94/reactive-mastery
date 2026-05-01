package com.spring.architectural.reactive.mastery.service;

import com.spring.architectural.reactive.mastery.data.dao.UserRepository;
import com.spring.architectural.reactive.mastery.data.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.ReactiveAuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService{

    private final ReactiveAuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtService jwtService;

    @Override
    public Mono<Map<String, String>> authenticate(String username, String password) {
        return authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password))
                .then(getUser(username))
                .map(this::createAuthResponse);
    }

    private Mono<User> getUser(String email){
        return userRepository.findByEmail(email);
    }

    private Map<String, String> createAuthResponse(User user){
        Map<String, String> result = new HashMap<>();
        result.put("userId", user.getId().toString());
        result.put("token", jwtService.generateJwt(user.getId().toString()));
        return result;
    }
}
