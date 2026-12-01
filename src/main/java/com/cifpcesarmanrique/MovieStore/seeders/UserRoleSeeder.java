package com.cifpcesarmanrique.MovieStore.seeders;

import com.cifpcesarmanrique.MovieStore.interfaces.IRoleService;
import com.cifpcesarmanrique.MovieStore.interfaces.IUserService;
import com.cifpcesarmanrique.MovieStore.models.Role;
import com.cifpcesarmanrique.MovieStore.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * Inicializa los roles y los usuarios de ejemplo si todavía no existen.
 */
@Component
public class UserRoleSeeder implements CommandLineRunner {
    @Autowired
    private IRoleService rs;

    @Autowired
    private IUserService us;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @Override
    public void run(String... args) {
        // Roles
        if (!rs.existsRole("ROLE_USER")) rs.createRole(new Role("ROLE_USER"));
        if (!rs.existsRole("ROLE_COMERCIAL")) rs.createRole(new Role("ROLE_COMERCIAL"));

        Role userRole = rs.getRole("ROLE_USER");
        Role comercialRole = rs.getRole("ROLE_COMERCIAL");

        // Usuarios
        createIfMissing("user", "supervisor1@moviestore.com", userRole);
        createIfMissing("comercial1", "comercial1@moviestore.com", comercialRole);
        createIfMissing("comercial2", "comercial2@moviestore.com", comercialRole);
    }

    // Crea el usuario con la clave encriptada solo si no existe
    private void createIfMissing(String movieFan, String email, Role role) {
        if (!us.existsByMovieFan(movieFan)) {
            us.createUser(new User(
                    movieFan,
                    encoder.encode("movieStore"),
                    email,
                    new ArrayList<>(List.of(role))));
        }
    }
}