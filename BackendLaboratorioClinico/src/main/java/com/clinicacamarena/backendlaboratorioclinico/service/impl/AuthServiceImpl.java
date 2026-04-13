package com.clinicacamarena.backendlaboratorioclinico.service.impl;

import com.clinicacamarena.backendlaboratorioclinico.dto.request.LoginRequestDTO;
import com.clinicacamarena.backendlaboratorioclinico.dto.response.AuthResponseDTO;
import com.clinicacamarena.backendlaboratorioclinico.model.security.Usuario;
import com.clinicacamarena.backendlaboratorioclinico.repository.security.UsuarioRepository;
import com.clinicacamarena.backendlaboratorioclinico.security.CustomUserDetailsService;
import com.clinicacamarena.backendlaboratorioclinico.security.JwtUtil;
import com.clinicacamarena.backendlaboratorioclinico.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UsuarioRepository usuarioRepository;
    private final JwtUtil jwtUtil;
    private final CustomUserDetailsService userDetailsService;
    private final AuthenticationManager authenticationManager;

    @Override
    public AuthResponseDTO login(LoginRequestDTO request) {
        // spring Security intenta autenticar osaea .. (compara el correo y la contraseña encriptada)
        // y si la contraseña está mal, esto lanzará un error automáticamente
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getCorreo(),
                        request.getPassword()
                )
        );

        // si llega hasta aquí, las credenciales son correctas.y pasamos Buscamos al usuario.
        Usuario usuario = usuarioRepository.findByCorreo(request.getCorreo())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        UserDetails userDetails = userDetailsService.loadUserByUsername(usuario.getCorreo());

        //fabricamos su "Pase VIP" osea Token JWT
        String jwtToken = jwtUtil.generateToken(userDetails);

        //devolvemos el token y los datos a Angular
        return AuthResponseDTO.builder()
                .token(jwtToken)
                .idUsuario(usuario.getIdUsuario())
                .correo(usuario.getCorreo())
                .rol(usuario.getRol().getNombreRol())
                .build();
    }
}
