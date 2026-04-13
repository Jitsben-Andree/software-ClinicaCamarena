package com.clinicacamarena.backendlaboratorioclinico.security;

import com.clinicacamarena.backendlaboratorioclinico.model.security.Usuario;
import com.clinicacamarena.backendlaboratorioclinico.repository.security.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    //esta es como el tradictor entre la db y el spring security
    private final UsuarioRepository usuarioRepository;

    @Override
    public UserDetails loadUserByUsername(String correo) throws UsernameNotFoundException {
        // buscamos el usuario por su correo
        Usuario usuario = usuarioRepository.findByCorreo(correo)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado con correo: " + correo));

        // traducimos nuestro : ROLL     al formato que entiende Spring Security
        SimpleGrantedAuthority authority = new SimpleGrantedAuthority("ROLE_" + usuario.getRol().getNombreRol().toUpperCase());

        // devolvemos el usuario en el formato de Spring Security
        return new User(
                usuario.getCorreo(),
                usuario.getPasswordHash(),
                Collections.singletonList(authority)
        );
    }
}
