package com.example.pcmarket.controller;

import com.example.pcmarket.payload.RegistrationDTO;
import com.example.pcmarket.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/registration")
    public ResponseEntity<String> registration(
            //@Valid check qilinadi oxirida
            @RequestBody RegistrationDTO dto){
        return ResponseEntity.ok(authService.registration(dto));
    }


}
