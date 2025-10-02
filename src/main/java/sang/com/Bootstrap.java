package sang.com;

import sang.com.domain.*;
import sang.com.repo.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class Bootstrap implements CommandLineRunner {
    private final UserAccountRepository userRepo;
    private final CategoryRepository categoryRepo;
    private final ProductRepository productRepo;

    @Override
    public void run(String... args) {
        if (userRepo.count() == 0) {
            userRepo.save(UserAccount.builder().username("admin").password("123").role(Role.ADMIN).build());
            userRepo.save(UserAccount.builder().username("user").password("123").role(Role.USER).build());
        }
        if (categoryRepo.count() == 0) {
            var cat = categoryRepo.save(Category.builder().name("Áo thun").description("Áo thun basic").build());
            productRepo.save(Product.builder()
                    .name("Áo thun cổ tròn")
                    .price(new BigDecimal("199000"))
                    .category(cat).build());
        }
    }
}
