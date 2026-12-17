package kh.edu.istad.stockms.init;

import kh.edu.istad.stockms.model.User;
import kh.edu.istad.stockms.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserInitialization implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(UserInitialization.class);

    private final UserRepository userRepository;

    @Override
    public void run(ApplicationArguments args) {
        if (userRepository.findByUsername("admin").isPresent()) {
            return;
        }

        User user = new User();
        user.setName("Administrator");
        user.setUsername("admin");
        user.setPassword("qwer");
        user.setActive(true);
        userRepository.save(user);
        log.info("Initialized administrator user");
    }
}
