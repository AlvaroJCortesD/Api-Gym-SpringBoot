package ni.edu.uam.ApiSpringboot.models;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "plan_gimnasio")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @ToString
public class Plan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_plan")
    private Long id;

    @Column(name = "nombre_plan", nullable = false, length = 100)
    private String nombre;

    @Column(name = "Costo_Plan", nullable = false)
    private Double costo;

    @OneToMany(mappedBy = "plan", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Socio> socios;
}