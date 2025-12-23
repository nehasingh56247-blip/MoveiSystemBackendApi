package com.p.service;

import java.util.List;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.p.dto.MoveiDto;
import com.p.entity.Movei;
import com.p.repo.MoveiRepo;

@Service
public class MoveiServiceImpl implements MoveiService {

	
	@Autowired
	private MoveiRepo moveiRepo;

	@Autowired
	private ModelMapper mapper;

	@Override
	public List<MoveiDto> getAllMoveis() {
		
		return moveiRepo.findAll().stream()
				.map(movei->mapper.map(movei, MoveiDto.class))
				.toList();
	}

	@Override
	public MoveiDto getById(Long id) {
		Movei movei = moveiRepo.findById(id).orElseThrow(() -> new RuntimeException("Movie not found"));
		return mapper.map(movei, MoveiDto.class);
	}

	@Override
	public MoveiDto createMovei(MoveiDto dto) {
		Movei movei = mapper.map(dto, Movei.class);
		Movei saved=moveiRepo.save(movei);
		return mapper.map(saved,MoveiDto.class);
	}

	@Override
	public MoveiDto updateMovei(Long id, MoveiDto dto) {
		Movei movei = moveiRepo.findById(id).orElseThrow(() -> new RuntimeException("Movie not found"));
		mapper.map(dto,movei);
		Movei updated = moveiRepo.save(movei); 
		return mapper.map(updated, MoveiDto.class);
		
	}

	@Override
	public void deleteById(Long id) {
		moveiRepo.deleteById(id);
		
	}

	
}
