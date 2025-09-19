package org.example;

import org.example.entidades.*;
import org.example.repositorios.InMemoryRepository;

import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        InMemoryRepository<Empresa> empresaRepository = new InMemoryRepository<>();
        System.out.println(" -----------PROBAMOS EL SISTEMA ----------");
        Pais argentina = Pais.builder().nombre("Argentina").
                build();

        // Crear Provincia
        Provincia mendoza = Provincia.builder()
                .nombre("Mendoza")
                .pais(argentina)
                .build();

        Localidad lujan = Localidad.builder()
                .nombre("Luján")
                .provincia(mendoza)
                .build();

        // Crear Domicilio
        Domicilio domicilio1 = Domicilio.builder()
                .calle("Terrada")
                .numero(123)
                .cp(5000)
                .localidad(lujan)
                .build();

        Domicilio domicilio2 = Domicilio.builder()
                .calle("Paso")
                .numero(333)
                .cp(5000)
                .localidad(lujan)
                .build();

        // Crear Sucursal
        Sucursal sucursalMendoza1 = Sucursal.builder()
                .nombre("Sucursal 1")
                .horaApertura(LocalTime.of(9, 0))
                .horaCierre(LocalTime.of(18, 0))
                .isCasaMatriz(false)
                .domicilio(domicilio1)
                .build();
        Sucursal sucursalMendoza2 = Sucursal.builder()
                .nombre("Sucursal 2")
                .horaApertura(LocalTime.of(9, 0))
                .horaCierre(LocalTime.of(18, 0))
                .isCasaMatriz(false)
                .domicilio(domicilio2)
                .build();

        // Crear Empresa
        Empresa empresa1 = Empresa.builder()
                .nombre("Empresa 1")
                .razonSocial("Razón Social 1")
                .cuit(203340051)
                .logo("Logo 1")
                .build();

        // Asignar Empresa -> Sucursal
        sucursalMendoza1.setEmpresa(empresa1);
        sucursalMendoza2.setEmpresa(empresa1);

        empresa1.getSucursales().add(sucursalMendoza1);
        empresa1.getSucursales().add(sucursalMendoza2);


        // Guardar Empresa en repositorio
        empresaRepository.save(empresa1);

        // Mostrar empresas
        System.out.println("-- Empresas --");
        List<Empresa> empresas = empresaRepository.findAll();
        empresas.forEach(System.out::println);

        // Buscar empresa por ID
        Optional<Empresa> empresaEncontrada = empresaRepository.findById(empresa1.getId());
        empresaEncontrada.ifPresent(e -> System.out.println("-- Empresa encontrada por ID: " + e));

        // Buscar empresa por nombre
        List<Empresa> empresasPorNombre = empresaRepository.genericFindByField("nombre", "Empresa 1");
        System.out.println("-- Empresas con nombre 'Empresa 1':");
        empresasPorNombre.forEach(System.out::println);

        // Actualizar empresa por ID
        Empresa empresaActualizada = Empresa.builder()
                .id(1L)
                .nombre("Empresa 1 Actualizada")
                .razonSocial("Razon Social 1 Actualizada")
                .cuit(11111111)
                .sucursales(empresa1.getSucursales())
                .build();

        empresaRepository.genericUpdate(1L, empresaActualizada);
        Optional<Empresa> empresaVerificada = empresaRepository.findById(empresa1.getId());
        empresaVerificada.ifPresent(e -> System.out.println("-- Empresa después de la actualización: " + e));

        // Eliminar empresa por ID
//        empresaRepository.genericDelete(1L);
//        Optional<Empresa> empresaEliminada = empresaRepository.findById(empresa1.getId());
//        if (empresaEliminada.isEmpty()) {
//            System.out.println("La empresa con ID 1 ha sido eliminada.");
//        }

        // Sucursales de una empresa
        Optional<Empresa> empresa = empresaRepository.findById(empresa1.getId());
        if (empresa.isPresent()) {
            System.out.println("--- Sucursales de la empresa con ID "  + ":");
            Set<Sucursal> sucursales = empresa.get().getSucursales();
            sucursales.forEach(System.out::println);
        } else {
            System.out.println("Empresa con ID " + " no encontrada.");
        }
    }
}