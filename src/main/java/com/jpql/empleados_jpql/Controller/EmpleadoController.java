package com.jpql.empleados_jpql.Controller;

import com.jpql.empleados_jpql.models.Empleado;
import com.jpql.empleados_jpql.servicios.EmpleadoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/empleados")

public class EmpleadoController {

    private final EmpleadoService servicio;

    public EmpleadoController(EmpleadoService servicio){
        this.servicio = servicio;
    }

    @GetMapping
    public List<Empleado> Mostrar(){
        return servicio.listarTodos();
    }

    @PostMapping
    public Empleado Guardar(@RequestBody Empleado empleado){
        return servicio.guardar(empleado);
    }

    @GetMapping("/salario/{cantidad}")
    public List<Empleado> salarioMayor(@PathVariable Double cantidad){
        return servicio.SalarioMayor(cantidad);
    }

    @GetMapping("/nombre/{nombre}")
    public List<Empleado> nombreEmpleado(@PathVariable String nombre){
        return servicio.buscarPorNombre(nombre);
    }
}
