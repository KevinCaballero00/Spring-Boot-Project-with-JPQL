package com.jpql.empleados_jpql.repositorio;

import com.jpql.empleados_jpql.models.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface EmpleadoRepositorio extends JpaRepository<Empleado, Long> {

    //Empleados con salario mayor al dado
    @Query("select e from Empleado e where e.salario > :salario")
    List<Empleado> buscarSalarioMayor(@Param("salario")Double salario);

    //Busca Empleados por nombre
    @Query("select e from Empleado e where e.nombre > :nombre")
    List<Empleado> buscarNombre(@Param("nombre")String nombre);
}
