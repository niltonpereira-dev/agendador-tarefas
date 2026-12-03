
        package com.niltonpereira.agendador_tarefas.infrastructure.security;

import com.niltonpereira.agendador_tarefas.business.dto.UsuarioDTO;
import com.niltonpereira.agendador_tarefas.infrastructure.client.UsuarioClient;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UsuarioClient usuarioClient;

    public UserDetails carregarDadosUsuario(String email, String token) {

        UsuarioDTO usuarioDTO =
                usuarioClient.buscarUsuarioPorEmail(email, token);

        return User.withUsername(usuarioDTO.getEmail())
                .password(usuarioDTO.getSenha())
                .authorities("ROLE_USER")
                .build();
    }

    @Override
    public UserDetails loadUserByUsername(String email) {
        throw new UnsupportedOperationException(
                "Utilize carregarDadosUsuario com o token JWT"
        );
    }
}
