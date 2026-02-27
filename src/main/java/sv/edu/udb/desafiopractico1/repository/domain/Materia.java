package sv.edu.udb.desafiopractico1.repository.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity // marcamos la clase como entidad
@Getter
@Setter
public class Materia {
    @Id
    //valor auto generado al momento de registrar materia
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombreMateria;

    @Column(nullable = false)
    private double nota;

    @Column(nullable = false)
    private String  ciclo;
}
        