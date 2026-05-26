package com.kh.subway.sandwich.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class SandwichDto {
	
	private Long sandwichNo;
	private String name;
	private Long vegNo;
	private Long sauceNo;
	private Long cookieNo;

}
