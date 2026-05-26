package com.kh.subway.order.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.kh.subway.order.model.dto.InsertOrderDto;
import com.kh.subway.order.model.service.OrderService;

import lombok.RequiredArgsConstructor;

@RequestMapping("order")
@Controller
@RequiredArgsConstructor
public class OrderController {
	/*
	 * orderservice로 값들 한번에 전달하고
	 * orderservice에서 memberdao, sandwichdao, orderdao에 각각 insert하고
	 * 하나의 트랜잭션으로 묶어서, 전부다 insert 되어야지만 return 1이 되게끔하기
	 */
	private OrderService orderService;
	
	@GetMapping
	public String insertOrder(InsertOrderDto order) {
		orderService.insertOrder(order);
		return "redirect:order";
	}

}
