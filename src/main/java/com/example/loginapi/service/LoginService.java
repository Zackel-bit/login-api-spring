/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.loginapi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.loginapi.model.Usuario;
import com.example.loginapi.repository.UsuarioRepository;
import jakarta.annotation.PostConstruct;

@Service
public class LoginService {

    @Autowired
    private UsuarioRepository repo;

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public boolean validarLogin(String username, String password) {

        Usuario user = repo.findByUsername(username);

        if (user == null) {
            return false;
        }

        return encoder.matches(password, user.getPassword());
    }

    public String encriptar(String password) {
        return encoder.encode(password);
    }
    
    @PostConstruct
    public void generarHash(){
        
        System.out.println("HASH 123456 = " + encriptar("123456"));
    }
}