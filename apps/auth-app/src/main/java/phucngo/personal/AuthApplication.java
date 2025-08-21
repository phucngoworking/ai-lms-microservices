package phucngo.personal;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import phucngo.personal.user.Role;
import phucngo.personal.user.User;
import phucngo.personal.user.UserRepository;

@Slf4j
@SpringBootApplication
public class AuthApplication {
    public static void main(String[] args) {
        SpringApplication.run(AuthApplication.class, args);
    }

//    @Bean
//    CommandLineRunner seedUsers(UserRepository users, PasswordEncoder encoder) {
//        return args -> {
//            seedIfMissing(users, encoder,
//                    "admin", "admin@example.com", "Admin@123", Role.ADMIN);
//            seedIfMissing(users, encoder,
//                    "instructor", "instructor@example.com", "Instructor@123", Role.INSTRUCTOR);
//            seedIfMissing(users, encoder,
//                    "student", "student@example.com", "Student@123", Role.STUDENT);
//
//            long count = users.count();
//            log.info("✅ Seed done. users_auth count = {}", count);
//        };
//    }
//
//    private void seedIfMissing(UserRepository users, PasswordEncoder encoder,
//                               String username, String email, String rawPwd, Role role) {
//        boolean exists = users.findByUsername(username).isPresent()
//                || users.findByEmail(email).isPresent();
//        if (exists) {
//            log.info("↪ user '{}' already exists, skip.", username);
//            return;
//        }
//        User u = new User(
//                username,
//                email,
//                encoder.encode(rawPwd),
//                true,
//                role
//        );
//        users.save(u);
//        log.info("➕ created user '{}' ({})", username, role);
//    }
}