package com.p.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MoveiDto {
	private Long id;
    private String title;
    private String director;
    private int releaseYear;
}
