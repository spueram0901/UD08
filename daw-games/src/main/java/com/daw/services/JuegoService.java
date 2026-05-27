package com.daw.services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.daw.persistence.entities.JuegoEntity;
import com.daw.persistence.entities.enums.Tipo;
import com.daw.persistence.repositories.JuegoRepository;
import com.daw.services.exceptions.JuegoException;
import com.daw.services.exceptions.JuegoNotFoundException;

@Service
public class JuegoService {

	@Autowired
	private JuegoRepository juegoRepository;

	public List<JuegoEntity> findAll() {
		return this.juegoRepository.findAll();
	}

	public JuegoEntity findById(Integer id) {
		if(!this.juegoRepository.existsById(id)) {
			throw new JuegoNotFoundException("No se encuentra el juego con id: " + id);
		}
		
		return this.juegoRepository.findById(id).get();
	}

	public JuegoEntity create(JuegoEntity j) {
		if(j.getFechaLanzamiento() == null) {
			j.setFechaLanzamiento(LocalDate.now());
		}
		
		j.setId(null);
		j.setCompletado(false);
		
		return this.juegoRepository.save(j);
	}

	public JuegoEntity update(Integer id, JuegoEntity j) {
		JuegoEntity juegoExistente = this.findById(id);

		if(j.getNombre() != null) {
			juegoExistente.setNombre(j.getNombre());
		}
		if(j.getGenero() != null) {
			juegoExistente.setGenero(j.getGenero());
		}
		if(j.getPlataformas() != null) {
			juegoExistente.setPlataformas(j.getPlataformas());
		}
		if(j.getPrecio() != null) {
			juegoExistente.setPrecio(j.getPrecio());
		}
		if(j.getDescargas() != null) {
			juegoExistente.setDescargas(j.getDescargas());
		}
		if(j.getFechaLanzamiento() != null) {
			juegoExistente.setFechaLanzamiento(j.getFechaLanzamiento());
		}
		if(j.getTipo() != null) {
			juegoExistente.setTipo(j.getTipo());
		}

		return this.juegoRepository.save(juegoExistente);
	}

	public void delete(Integer id) {
		if(!this.juegoRepository.existsById(id)) {
			throw new JuegoNotFoundException("No se encuentra el juego con id: " + id);
		}

		this.juegoRepository.deleteById(id);
	}

	public List<JuegoEntity> findByGenero(String genero) {
		return this.juegoRepository.findByGeneroIgnoreCase(genero);
	}

	public List<JuegoEntity> findByNombre(String nombre) {
		return this.juegoRepository.findByNombreContainingIgnoreCase(nombre);
	}

	public List<JuegoEntity> findByPlataforma(String plataforma) {
		return this.juegoRepository.findByPlataformasContainingIgnoreCase(plataforma);
	}

	public List<JuegoEntity> findExpansiones() {
		return this.juegoRepository.findByTipo(Tipo.EXPANSIÓN);
	}

	public List<JuegoEntity> findDlcs() {
		return this.juegoRepository.findByTipo(Tipo.DLC);
	}

	public List<JuegoEntity> findJuegosBase() {
		return this.juegoRepository.findByTipo(Tipo.BASE);
	}

	public List<JuegoEntity> findByPrecio(Double min, Double max) {
		return this.juegoRepository.findByPrecioBetween(min, max);
	}

	public List<JuegoEntity> findTop5Descargas() {
		return this.juegoRepository.findTop5ByOrderByDescargasDesc();
	}

	public JuegoEntity completar(Integer id) {
		JuegoEntity j = this.findById(id);

		j.setCompletado(!j.isCompletado());

		return this.juegoRepository.save(j);
	}

	public void aplicarDescuento(String genero, Double porcentaje) {
		List<JuegoEntity> juegos = this.juegoRepository.findByGeneroIgnoreCase(genero);
		for (JuegoEntity juego : juegos) {
			Double nuevoPrecio = juego.getPrecio() * (1 - porcentaje);
			juego.setPrecio(nuevoPrecio);
			this.juegoRepository.save(juego);
		}
	}
}
