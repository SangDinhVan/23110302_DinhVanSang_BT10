package sang.com.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity @Table(name="categories")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Category {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message="Tên không được để trống")
    @Size(min=2, max=60, message="Tên từ 2-60 ký tự")
    @Column(nullable=false, length=60, unique=true)
    private String name;

    @Size(max=255, message="Mô tả tối đa 255 ký tự")
    private String description;
}
