package com.example.demo.config;

import java.util.Collections;

import com.example.demo.Utilizador;
import com.example.demo.repository.UtilizadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    private UtilizadorRepository utilizadorRepository;

    // Método obrigatório do UserDetailsService, chamado pelo Spring Security no login
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Procura o utilizador no banco de dados pelo username
        Utilizador utilizador = utilizadorRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Utilizador não encontrado: " + username));

        // Cria um objeto User (do Spring Security) com nome, senha e permissões (roles)
        return User.withUsername(utilizador.getUsername())
                .password(utilizador.getPassword())
                .authorities(Collections.singletonList(
                    new SimpleGrantedAuthority("ROLE_" + utilizador.getRole()) // Define a role com prefixo "ROLE_"
                ))
                .build();
    }
}
