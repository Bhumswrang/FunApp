package SpringBootMain.config;

import SpringBootMain.model.user.User;
import SpringBootMain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        try {
            // Create admin user if not exists
            if (userRepository.findByUsername("admin").isEmpty()) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setEmail("admin@funapp.com");
                admin.setRole("ROLE_ADMIN");
                admin.setActive(true);
                admin.setCreatedBy("system");
                User savedAdmin = userRepository.save(admin);
                log.info("Created admin user with id: {}", savedAdmin.getId());
            }

            // Create regular user if not exists
            if (userRepository.findByUsername("user").isEmpty()) {
                User user = new User();
                user.setUsername("user");
                user.setPassword(passwordEncoder.encode("user123"));
                user.setEmail("user@funapp.com");
                user.setRole("ROLE_USER");
                user.setActive(true);
                user.setCreatedBy("system");
                User savedUser = userRepository.save(user);
                log.info("Created regular user with id: {}", savedUser.getId());
            }
        } catch (Exception e) {
            log.error("Error initializing users: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to initialize users", e);
        }
    }
}