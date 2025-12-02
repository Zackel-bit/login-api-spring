/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.loginapi.controller;

import com.example.loginapi.dto.LoginRequest;
import com.example.loginapi.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/login")
@CrossOrigin(origins = "*")
public class LoginController {

    @Autowired
    private LoginService loginService;

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public String login(@RequestBody LoginRequest loginRequest) {

        String username = loginRequest.getUsername();
        String password = loginRequest.getPassword();

        boolean valido = loginService.validarLogin(username, password);

        if (valido) {
            return "{\"message\": \"Login exitoso\"}";
        } else {
            return "{\"message\": \"Credenciales invalidas\"}";
        }
    }

    @GetMapping("/status")
    public String status() {
        return "{\"status\": \"Servidor activo\"}";
    }
}