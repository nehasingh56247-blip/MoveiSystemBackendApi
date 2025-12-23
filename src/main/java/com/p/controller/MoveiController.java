package com.p.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.p.dto.MoveiDto;

import com.p.service.MoveiService;

@RestController
@RequestMapping("/api/moveis")
public class MoveiController {

	@Autowired
	private MoveiService moveiService;

	@GetMapping
	public ResponseEntity<List<MoveiDto>> getAllMoveis() {
		return ResponseEntity.ok(moveiService.getAllMoveis());
	}

	@GetMapping("/{id}")
	public ResponseEntity<MoveiDto> getById(@PathVariable Long id) {
		return ResponseEntity.ok(moveiService.getById(id));
	}

	@PostMapping
	public ResponseEntity<MoveiDto> createMovei(@RequestBody MoveiDto dto) {
		return ResponseEntity.ok(moveiService.createMovei(dto));
	}

	@PutMapping("/{id}")
	public ResponseEntity<MoveiDto> updateMovei(@PathVariable Long id, @RequestBody MoveiDto dto) {
		return ResponseEntity.ok(moveiService.updateMovei(id, dto));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteById(@PathVariable Long id) {
		moveiService.deleteById(id);
		return ResponseEntity.noContent().build();
	}
}
