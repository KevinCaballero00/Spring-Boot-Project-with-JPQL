package com.jpql.empleados_jpql.servicios;

import com.jpql.empleados_jpql.models.Empleado;
import com.jpql.empleados_jpql.repositorio.EmpleadoRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpleadoService {

    private final EmpleadoRepositorio repositorio;

    public EmpleadoService(EmpleadoRepositorio repositorio){
        this.repositorio = repositorio;
    }

    public List<Empleado> listarTodos(){
        return repositorio.findAll();
    }

    public Empleado guardar(Empleado empleado){
        return repositorio.save(empleado);
    }

    public List<Empleado> SalarioMayor(Double salario){
        return repositorio.buscarSalarioMayor(salario);
    }

    public List<Empleado> buscarPorNombre(String nombre){
        return repositorio.buscarNombre(nombre);
    }
}
