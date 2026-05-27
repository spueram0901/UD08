package com.daw.web.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.daw.persistence.entities.JuegoEntity;
import com.daw.services.JuegoService;
import com.daw.services.exceptions.JuegoException;
import com.daw.services.exceptions.JuegoNotFoundException;

@RestController
@RequestMapping("/juegos")
public class JuegoController {
	
	@Autowired
	private JuegoService juegoService;
	
	@GetMapping
	public ResponseEntity<List<JuegoEntity>> list() {
		return ResponseEntity.ok(this.juegoService.findAll());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<?> findById(@PathVariable Integer id) {
		try {
			return ResponseEntity.ok(this.juegoService.findById(id));
		}
		catch(JuegoNotFoundException ex) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
		}
	}
	
	@PostMapping
	public ResponseEntity<?> create(@RequestBody JuegoEntity juegoEntity) {
		try {
			return ResponseEntity.status(HttpStatus.CREATED).body(this.juegoService.create(juegoEntity));
		}
		catch(JuegoException ex) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
		}
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> update(@PathVariable Integer id, @RequestBody JuegoEntity juegoEntity) {
		try {
			return ResponseEntity.ok(this.juegoService.update(id, juegoEntity));
		}
		catch(JuegoNotFoundException ex) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
		}
		catch(JuegoException ex) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> delete(@PathVariable Integer id) {
		try {
			this.juegoService.delete(id);
			return ResponseEntity.ok("Juego eliminado correctamente.");
		}
		catch(JuegoNotFoundException ex) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
		}
	}

	@GetMapping("/genero")
	public ResponseEntity<List<JuegoEntity>> findByGenero(@RequestParam String genero) {
		return ResponseEntity.ok(this.juegoService.findByGenero(genero));
	}

	@GetMapping("/nombre")
	public ResponseEntity<List<JuegoEntity>> findByNombre(@RequestParam String nombre) {
		return ResponseEntity.ok(this.juegoService.findByNombre(nombre));
	}

	@GetMapping("/plataforma")
	public ResponseEntity<List<JuegoEntity>> findByPlataforma(@RequestParam String plataforma) {
		return ResponseEntity.ok(this.juegoService.findByPlataforma(plataforma));
	}

	@GetMapping("/expansiones")
	public ResponseEntity<List<JuegoEntity>> findExpansiones() {
		return ResponseEntity.ok(this.juegoService.findExpansiones());
	}

	@GetMapping("/dlc")
	public ResponseEntity<List<JuegoEntity>> findDlcs() {
		return ResponseEntity.ok(this.juegoService.findDlcs());
	}

	@GetMapping("/base")
	public ResponseEntity<List<JuegoEntity>> findJuegosBase() {
		return ResponseEntity.ok(this.juegoService.findJuegosBase());
	}

	@GetMapping("/precio")
	public ResponseEntity<List<JuegoEntity>> findByPrecio(@RequestParam Double min, @RequestParam Double max) {
		return ResponseEntity.ok(this.juegoService.findByPrecio(min, max));
	}

	@GetMapping("/exitos")
	public ResponseEntity<List<JuegoEntity>> findTop5Descargas() {
		return ResponseEntity.ok(this.juegoService.findTop5Descargas());
	}

	@PutMapping("/{id}/completar")
	public ResponseEntity<?> completar(@PathVariable Integer id) {
		try {
			return ResponseEntity.ok(this.juegoService.completar(id));
		}
		catch(JuegoNotFoundException ex) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
		}
		catch(JuegoException ex) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
		}
	}

	@PutMapping("/descuento")
	public ResponseEntity<?> aplicarDescuento(@RequestParam String genero, @RequestParam Double porcentaje) {
		this.juegoService.aplicarDescuento(genero, porcentaje);
		return ResponseEntity.ok("Descuento aplicado correctamente.");
	}

}
