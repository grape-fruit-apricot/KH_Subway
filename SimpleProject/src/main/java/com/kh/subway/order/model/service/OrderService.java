package com.kh.subway.order.model.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kh.subway.member.model.dao.MemberDao;
import com.kh.subway.member.model.dto.MemberDto;
import com.kh.subway.order.model.dao.OrderDao;
import com.kh.subway.order.model.dto.InsertOrderDto;
import com.kh.subway.order.model.dto.OrderDto;
import com.kh.subway.sandwich.model.dao.SandwichDao;
import com.kh.subway.sandwich.model.dto.SandwichDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {
	private MemberDao memberDao;
	private SandwichDao sandwichDao;
	private OrderDao orderDao;
	
	@Transactional
	public int insertOrder(InsertOrderDto insertOrder) {
		MemberDto member = insertOrder.getMember();
		SandwichDto sandwich = insertOrder.getSandwich();
		OrderDto order = insertOrder.getOrder();
		memberDao.insertMember(member);
		sandwichDao.insertSandwich(sandwich);
		insertOrder(order);
	}
	
	@Transactional
	private int insertOrder(OrderDto order) {
		orderDao.insertOrder(order);
	}

}
