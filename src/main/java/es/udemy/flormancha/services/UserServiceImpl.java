package es.udemy.flormancha.services;

import es.udemy.flormancha.entities.Rol;
import es.udemy.flormancha.entities.Usuario;
import es.udemy.flormancha.repositories.RolRepository;
import es.udemy.flormancha.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UsuarioService{
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private RolRepository rolRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;


    /**
     * Metodo que devuelve todos los usuarios
     * @return Lista de usuarios almacenados en la base de datos
     */
    @Override
    @Transactional(readOnly = true) //indicamos que solo lectura.
    public List<Usuario> findAll() {
        return (List<Usuario>) usuarioRepository.findAll();
    }

    /**
     * Metodo que guarda un usuario asignando los roles correspondientes. Por defecto ROLE_USER
     * Y si el valor de es admin es true, se le asigna tambien ROLE_ADMIN
     * Además encripta la contraseña antes de guardarla mediante el PasswordEncoder
     * @param usuario Usuario a guardar
     * @return Usuario guardado
     */
    @Override
    public Usuario save(Usuario usuario) {
        // Si o si al registrar un usuario, por defecto sera ROLE_USER
        Optional<Rol> optionalRol = rolRepository.findByName("ROLE_USER");
        List<Rol> roles = new ArrayList<>();
        optionalRol.ifPresent(role -> roles.add(role));

        // Si el usuario es admin, se le asigna el rol ROLE_ADMIN
        if (usuario.isAdmin()) {
            Optional<Rol> optionalRoleAdmin = rolRepository.findByName("ROLE_ADMIN");
            optionalRoleAdmin.ifPresent(role -> roles.add(role));
        }

        usuario.setRoles(roles);
        String encodedPassword = passwordEncoder.encode(usuario.getPassword()); //Encripta aqui
        usuario.setPassword(encodedPassword);
        return usuarioRepository.save(usuario);

    }

    @Override
    public boolean existsByUsername(String username) {
        return usuarioRepository.existsByUsername(username);
    }

    @Override
    public Usuario findByUsername(String username) {
        return usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }
}
