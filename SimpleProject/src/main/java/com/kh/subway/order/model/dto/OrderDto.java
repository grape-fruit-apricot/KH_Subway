package com.kh.subway.order.model.dto;

import java.sql.Date;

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
public class OrderDto {
	
	private Long orderNo;
	private Long memNo;
	private Long sandwichNo;
	private String orderMemo;
	private String payment;
	private Date orderDate;
	private String status;

}
