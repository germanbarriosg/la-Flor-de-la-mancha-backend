package es.udemy.flormancha;

import es.udemy.flormancha.entities.Instrumento;
import es.udemy.flormancha.entities.Rol;
import es.udemy.flormancha.entities.Usuario;
import es.udemy.flormancha.repositories.InstrumentoRepository;
import es.udemy.flormancha.repositories.RolRepository;
import es.udemy.flormancha.repositories.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final RolRepository rolRepository;
    private final InstrumentoRepository instrumentoRepository;

    public DataInitializer(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder, RolRepository rolRepository, InstrumentoRepository instrumentoRepository) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.rolRepository = rolRepository;
        this.instrumentoRepository = instrumentoRepository;
    }



    @Override
    public void run(String... args) throws Exception {
        // Obtener rol ROLE_ADMIN de la BD
        Rol rolAdmin = rolRepository.findByName("ROLE_ADMIN")
                .orElseThrow(() -> new RuntimeException("No existe el rol ROLE_ADMIN en la BD"));
        Rol rolUser = rolRepository.findByName("ROLE_USER")
                .orElseThrow(() -> new RuntimeException("No existe el rol ROLE_USER en la BD"));

        // Crear usuario admin
        Usuario admin = new Usuario();
        admin.setNombre("Administrador");
        admin.setApellidos("Del Sistema");
        admin.setUsername("admin");
        admin.setPassword(passwordEncoder.encode("admin123")); // contraseña encriptada
        admin.setActivo(true);
        admin.setEmail("admin@admin.com");
        admin.setTelefono("666123457");
        admin.setMiembroDesde("2005");

        admin.getRoles().add(rolAdmin);

        usuarioRepository.save(admin);

        System.out.println("Usuario ADMIN creado correctamente.");

        //Crear usuario User
        Usuario user = new Usuario();
        user.setNombre("German");
        user.setApellidos("Barrios Garcia");
        user.setUsername("gbarrios");
        user.setPassword(passwordEncoder.encode("1234")); // contraseña encriptada
        user.setActivo(true);
        user.setEmail("gbarrios@flormancha.com");
        user.setTelefono("606691149");
        user.setMiembroDesde("2015");
        user.getRoles().add(rolUser);



        Instrumento instrumento = instrumentoRepository.findByNombre("Trombon")
                        .orElseThrow(() -> new RuntimeException("No existe el instrumento Trombon en la BD"));
        if (user.getInstrumentos() == null) {
            user.setInstrumentos(new HashSet<>());
        }
        user.getInstrumentos().add(instrumento);

        usuarioRepository.save(user);

        System.out.println("Usuario USER creado correctamente.");

    }
}
