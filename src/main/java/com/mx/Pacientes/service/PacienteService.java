package com.mx.Pacientes.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.mx.Pacientes.dao.PacienteDao;
import com.mx.Pacientes.dto.MedicoModel;
import com.mx.Pacientes.dto.Respuesta;
import com.mx.Pacientes.entidad.Paciente;

@Service
public class PacienteService {
   private PacienteDao pacienteDao;
   private RestTemplate restTemplate;
   
   public PacienteService(PacienteDao pacienteDao, RestTemplate restTemplate) {
	   this.pacienteDao = pacienteDao;
	   this.restTemplate = restTemplate;
   }
   
   public ResponseEntity<List<Paciente>> getAllPacientes(){
	   if (pacienteDao.findAll().isEmpty()) {
		return ResponseEntity.noContent().build();
	 }
	   return ResponseEntity.ok(pacienteDao.findAll());
   }
   
   public Respuesta guardar(Paciente paciente) {
	   Respuesta rs = new Respuesta();
	   if (pacienteDao.existsById(paciente.getCurp())) {
	       rs.setMensaje("El paciente no se registro por que el curp ya existe");
	       rs.setSucces(false);
	       rs.setObj(paciente.getCurp());
	       return rs;
	   }
	   MedicoModel medico = restTemplate.getForObject(
			                "http://localhost:9002/medicos/buscar/"+paciente.getIdMedico(), MedicoModel.class);
	   if (medico == null) {
		rs.setMensaje("El medico que tratas de asignarle al paciente no existe");
		rs.setSucces(false);
		rs.setObj(medico);
		return rs;
	}
	   pacienteDao.save(paciente);
	   rs.setMensaje("El paciente ha sido registrado");
	   rs.setSucces(true);
	   rs.setObj(paciente);
	   return rs;
   }
   
   public Respuesta editar(Paciente paciente) {
	   Respuesta rs = new Respuesta();
	   if (pacienteDao.existsById(paciente.getCurp())) {
		pacienteDao.save(paciente);
		rs.setMensaje("El paciente has sido editado");
		rs.setSucces(true);
		rs.setObj(paciente);
		return rs;
	}
	   rs.setMensaje("El paciente que tratas de editar no existe");
	   rs.setSucces(false);
	   rs.setObj(paciente.getCurp());
	   return rs;
  }
   public Respuesta elimniar (Paciente paciente) {
	   Respuesta rs = new Respuesta();
	   MedicoModel medico = restTemplate.getForObject(
			                "http://localhost:9002/medicos/buscar/", MedicoModel.class);
	   if (!pacienteDao.existsById(paciente.getCurp())) {
		rs.setMensaje("El paciente que tratas de eliminar no existe");
		rs.setSucces(false);
		rs.setObj(paciente.getCurp());
		return rs;
	 }
	 rs.setObj(pacienteDao.findById(paciente.getCurp()));
	 rs.setSucces(true);
	 rs.setMensaje("El paciente a sido eliminado");
	 pacienteDao.delete(paciente);
	 return rs;
   }
   
   public ResponseEntity<Paciente> buscar(String curp){
	   Paciente pacientes = pacienteDao.findById(curp).orElse(null);
	   if (pacientes == null) {
		return ResponseEntity.noContent().build();
	}
	   return ResponseEntity.ok(pacientes);
   }
   
   public ResponseEntity<List<Paciente>> buscarPorIdMedico(int id){
	   List<Paciente> pacientes = pacienteDao.findByIdMedico(id);
	   if (pacientes.isEmpty()) {
		return ResponseEntity.noContent().build();
	}
	   return ResponseEntity.ok(pacientes);
   }
   
   public ResponseEntity<List<Paciente>> buscarPorNumeroClinica(long id){
	   List<Paciente> pacientes = pacienteDao.findByNumeroClinica(id);
	   if (pacientes.isEmpty()) {
		return ResponseEntity.noContent().build();
	}
	   return ResponseEntity.ok(pacientes);
   }
}
