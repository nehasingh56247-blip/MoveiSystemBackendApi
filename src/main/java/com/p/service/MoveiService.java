package com.p.service;

import java.util.List;

import com.p.dto.MoveiDto;

public interface MoveiService {
	
	List<MoveiDto> getAllMoveis();
	
	MoveiDto getById(Long id);
	
	MoveiDto createMovei(MoveiDto dto);
	
	MoveiDto updateMovei(Long id,MoveiDto dto);
	
	void deleteById(Long id);

}
