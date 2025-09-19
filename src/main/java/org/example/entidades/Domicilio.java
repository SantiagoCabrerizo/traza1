package org.example.entidades;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "localidad")
public class Domicilio {
    private String calle;
    private Integer numero;
    private Integer cp;

    private Localidad localidad;
}
