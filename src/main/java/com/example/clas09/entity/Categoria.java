
package com.example.clas09.entity;

/**
 *
 * @author REYNABARRETOBENJAMIN
 */
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "categoria")
@Data                   // Genera getters, setters, toString, equals y hashCode
@NoArgsConstructor       // Constructor vacío
@AllArgsConstructor      // Constructor con todos los campos
@Builder      
public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCategoria;

    private String nombre;
    private String descripcion;

    @OneToMany(mappedBy = "categoria", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<Producto> productos;
}
