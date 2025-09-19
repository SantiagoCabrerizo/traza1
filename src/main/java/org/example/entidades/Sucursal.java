package org.example.entidades;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalTime;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "empresa")
public class Sucursal {
    private String nombre;
    private LocalTime horaApertura;
    private LocalTime horaCierre;
    private Boolean isCasaMatriz;

    private Domicilio domicilio;
    private Empresa empresa;
}
