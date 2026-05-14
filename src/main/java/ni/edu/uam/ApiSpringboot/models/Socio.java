package ni.edu.uam.ApiSpringboot.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "socio")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @ToString
public class Socio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_socio")
    private Long id;

    @Column(name = "nombre_socio", nullable = false, length = 100)
    private String nombre;

    @Column(name = "carnet_socio", nullable = false, unique = true)
    private String carnet;

    @ManyToOne
    @JoinColumn(name = "id_plan")
    private Plan plan;
}