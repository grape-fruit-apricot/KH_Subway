package com.kh.subway.order.model.dao;

import org.apache.ibatis.annotations.Mapper;

import com.kh.subway.order.model.dto.OrderDto;

@Mapper
public interface OrderDao {
	int insertOrder(OrderDto order);

}
