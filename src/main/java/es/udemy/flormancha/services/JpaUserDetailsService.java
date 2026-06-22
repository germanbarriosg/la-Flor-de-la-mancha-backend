package es.udemy.flormancha.services;

import es.udemy.flormancha.entities.Usuario;
import es.udemy.flormancha.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class JpaUserDetailsService implements UserDetailsService {
    @Autowired
    private UsuarioRepository usuarioRepository;

    @Transactional(readOnly = true)//es una consulta de solo lectura
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<Usuario> userOptional = usuarioRepository.findByUsername(username);
        if(userOptional.isEmpty()) {
            throw new UsernameNotFoundException(String.format("El usuario %s no existe en el sistema", username));
        }

        // Extrae el objeto Usuario del Optional
        Usuario usuario = userOptional.orElseThrow();

        /**
        * Spring Security no entiende directamente tus objetos Role, pero sí entiende “GrantedAuthorities”,
        * que son permisos en forma de texto.Por eso se mapean (se transforman) los roles a objetos SimpleGrantedAuthority.
        **/
        List<GrantedAuthority> authorities = usuario.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority(role.getName()))
                .collect(Collectors.toList());


        /**
        * Este User no es tu entidad Usuario, sino el User de Spring Security (org.springframework.security.core.userdetails.User).
         * Representa un usuario autenticado dentro del contexto de seguridad de Spring.
        **/
        return User
                .builder()
                .username(usuario.getUsername())
                .password(usuario.getPassword())
                .authorities(authorities)
                .disabled(!usuario.isActivo())
                .build();
    }

    /**
     * ¿Que esta pasando en esta clase?
     *
     * 1. El usuario envía un login (por ejemplo, /login con username y password).
     *
     * 2, Spring Security intercepta la petición.
     *
     * 3. Llama automáticamente a loadUserByUsername(username) de tu clase JpaUserDetailsService.
     *
     * 4. Este metodo busca el usuario, obtiene sus roles, y devuelve un UserDetails a Spring.
     *
     * 5. Spring compara la contraseña enviada con la contraseña encriptada de la base de datos (BCryptPasswordEncoder).
     *
     * 6. Si todo coincide, crea una sesión autenticada y asocia los roles a ese usuario.
     */
}
