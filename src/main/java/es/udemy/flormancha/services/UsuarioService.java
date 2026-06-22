package es.udemy.flormancha.services;

import es.udemy.flormancha.entities.Usuario;

import java.util.List;

public interface UsuarioService {
    List<Usuario> findAll();
    Usuario save(Usuario usuario);
    boolean existsByUsername(String username);
    Usuario findByUsername(String username);
}
