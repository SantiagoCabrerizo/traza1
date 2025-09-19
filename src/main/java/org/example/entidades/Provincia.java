package org.example.entidades;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class Provincia {
    private String nombre;
    @Builder.Default
    private Set<Localidad> localidades = new HashSet<>();
    private Pais pais;

    @Override
    public String toString() {
        return "Provincia{" + "nombre=" + nombre + ", pais=" + pais + ", localidades=" + localidades + "}";
    }
}
