package sang.com.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="users")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UserAccount {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, unique=true, length=50)
    private String username;

    @Column(nullable=false, length=100)
    private String password; // demo: plaintext; thực tế nên mã hóa

    @Enumerated(EnumType.STRING)
    @Column(nullable=false, length=10)
    private Role role;
}
