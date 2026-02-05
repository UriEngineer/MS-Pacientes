package com.mx.Pacientes.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.Pacientes.entidad.Paciente;
import java.util.List;


public interface PacienteDao extends JpaRepository<Paciente, String>{
    //Consultas jpa
	List<Paciente> findByIdMedico(int idMedico);
	
	List<Paciente> findByNumeroClinica(long numeroClinica);
}
