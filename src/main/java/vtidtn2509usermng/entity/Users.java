package vtidtn2509usermng.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@Table(name = "user")
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "username")
    private String username;

    @Column(name = "password")
    private String password;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "role")
    private String role;

    @ManyToOne(fetch =  FetchType.LAZY)
    @JoinColumn(name = "department_id", insertable = false, updatable = false)
    private Departments department;

}
