package examen.demo.domain;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "usuario")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "rol")
@EqualsAndHashCode(exclude = "rol")
public class Usuario {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable=false)
    private String nombre;
    
    @Column(nullable=false)
    private String apellido;
    
    @Column(unique = true, nullable=false)
    private String email;
    
    @Column(nullable=false)
    private String password;
    
    private Boolean activo = true;
    
    @ManyToOne
    @JoinColumn(name="rol_id", nullable=false)
    private Rol rol;
    
    private LocalDateTime fechaCreacion = LocalDateTime.now();
}