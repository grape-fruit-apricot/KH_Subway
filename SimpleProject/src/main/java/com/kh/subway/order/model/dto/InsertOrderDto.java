package com.kh.subway.order.model.dto;

import com.kh.subway.member.model.dto.MemberDto;
import com.kh.subway.sandwich.model.dto.SandwichDto;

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
public class InsertOrderDto {
	private MemberDto member;
	private SandwichDto sandwich;
	private OrderDto order;

}
