package sang.com.service;

import sang.com.domain.UserAccount;
import sang.com.repo.UserAccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserAccountRepository userRepo;

    public Optional<UserAccount> login(String username, String password) {
        return userRepo.findByUsername(username)
                .filter(u -> u.getPassword().equals(password)); // demo
    }
}
