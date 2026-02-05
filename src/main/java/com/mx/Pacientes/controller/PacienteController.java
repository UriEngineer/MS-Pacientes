package com.mx.Pacientes.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.Pacientes.dto.Respuesta;
import com.mx.Pacientes.entidad.Paciente;
import com.mx.Pacientes.service.PacienteService;

@RestController
@RequestMapping("pacientes")
@CrossOrigin
public class PacienteController {
    @Autowired
    PacienteService service;
    
    @GetMapping("listar")
    public ResponseEntity<List<Paciente>> listar(){
    	return service.getAllPacientes();
    }
    
    @PostMapping("guardar")
    public Respuesta guardar(@RequestBody Paciente paciente) {
    	return service.guardar(paciente);
    }
    
    @PostMapping("editar")
    public Respuesta editar(@RequestBody Paciente paciente) {
    	return service.editar(paciente);
    }
    
    @PostMapping("elimniar")
    public Respuesta eliminar(@RequestBody Paciente paciente) {
    	return service.elimniar(paciente);
    }
    
    @GetMapping("buscar/{curp}")
    public ResponseEntity<Paciente> buscar(@PathVariable("curp")String curp){
    	return service.buscar(curp);
    }
    
    @GetMapping("buscarPorMedico/{id}")
    public ResponseEntity<List<Paciente>> buscarPorMedico(@PathVariable("id")int id){
    	return service.buscarPorIdMedico(id);
    }
    
    @GetMapping("buscarPorClinica/{id}")
    public ResponseEntity<List<Paciente>> buscarPorclinica(@PathVariable("id")int id){
    	return service.buscarPorNumeroClinica(id);
    }
}
