package com.gestion.empleados.repository;

import com.gestion.empleados.entidades.Empleado;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface EmpleadoRepository extends PagingAndSortingRepository<Empleado, Long> {

}
