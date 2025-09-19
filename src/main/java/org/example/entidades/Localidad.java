package org.example.entidades;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class Localidad {
    private String nombre;
    @Builder.Default
    private Set<Domicilio> domicilios = new HashSet<>();
    private Provincia provincia;

    @Override
    public String toString() {
        return "Localidad{" + "nombre=" + nombre + ", provincia=" + (provincia == null ? "null" : provincia.getNombre()) + "}";
    }

}
