package com.schoole.securityservice.service;

import com.schoole.securityservice.config.RabbitMQConfig;
import com.schoole.securityservice.dto.LoginRequest;
import com.schoole.securityservice.dto.RegisterRequest;
import com.schoole.securityservice.dto.TokenPair;
import com.schoole.securityservice.dto.UserEvent;
import com.schoole.securityservice.model.Role;
import com.schoole.securityservice.model.User;
import com.schoole.securityservice.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final RabbitTemplate rabbitTemplate;

    @Transactional
    public void registerUser(RegisterRequest registerRequest){

        if (userRepository.existsByUsername(registerRequest.getUsername())){
            throw new IllegalArgumentException("Username is already in use");
        }

        // 1. Sauvegarde l'utilisateur
        User user = User.builder()
                .username(registerRequest.getUsername())
                .password(passwordEncoder.encode(registerRequest.getPassword()))
                .role(registerRequest.getRole())
                .build();

        User savedUser = userRepository.save(user);

        // 2. Préparer l'événement pour RabbitMQ
        UserEvent userEvent = UserEvent.builder()
                .userId(savedUser.getId())
                .role(savedUser.getRole().name())
                .email(savedUser.getUsername())
                .nom(registerRequest.getNom())
                .prenom(registerRequest.getPrenom())
                .matricule(registerRequest.getMatricule())
                .niveau(registerRequest.getNiveau())
                .dateNaissance(registerRequest.getDateNaissance())
                .profession(registerRequest.getProfession())
                .phone(registerRequest.getPhone())
                .enfantsIds(registerRequest.getEnfantsIds())
                .poste(registerRequest.getPoste())
                .build();

        rabbitTemplate.convertAndSend(
                RabbitMQConfig.EXCHANGE,
                RabbitMQConfig.ROUTING_KEY,
                userEvent
        );
    }
    public TokenPair login(LoginRequest loginRequest){
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                loginRequest.getUsername(),
                loginRequest.getPassword()
        ));
        SecurityContextHolder.getContext().setAuthentication(authentication);
        return jwtService.generateTokenPair(authentication);
    }
}