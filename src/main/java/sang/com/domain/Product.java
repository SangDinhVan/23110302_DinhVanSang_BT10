package sang.com.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Entity @Table(name="products")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message="Tên không được để trống")
    @Size(min=2, max=80, message="Tên 2-80 ký tự")
    @Column(nullable=false, length=80)
    private String name;

    @NotNull(message="Giá không được trống")
    @DecimalMin(value="0.0", inclusive=false, message="Giá phải > 0")
    @Digits(integer=10, fraction=2, message="Giá không hợp lệ")
    @Column(nullable=false, precision=12, scale=2)
    private BigDecimal price;

    @ManyToOne(optional=false)
    @JoinColumn(name="category_id")
    @NotNull(message="Phải chọn category")
    private Category category;
}
