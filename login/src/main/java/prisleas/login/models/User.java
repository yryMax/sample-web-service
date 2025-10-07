package prisleas.login.models;

import jakarta.persistence.*; // 确保导入的包是 jakarta.persistence.*
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users")
@Data
@AllArgsConstructor
@NoArgsConstructor // 确保添加无参构造函数
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 添加自增生成策略
    @Column(nullable = false, unique = true)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    public User(String username, String encodedPassword) {
        this.username = username;
        this.password = encodedPassword;
    }

    // 可以省略的构造函数，使用 @Data 自动生成
}
