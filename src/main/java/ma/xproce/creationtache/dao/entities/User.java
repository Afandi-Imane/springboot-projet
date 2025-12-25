package ma.xproce.creationtache.dao.entities;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data

@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nom;
    private String pswrd;
    @OneToOne(mappedBy = "Tache")
    private Tache tache;
}
