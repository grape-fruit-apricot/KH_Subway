package com.kh.subway.sandwich.model.dao;

import org.apache.ibatis.annotations.Mapper;

import com.kh.subway.sandwich.model.dto.SandwichDto;

@Mapper
public interface SandwichDao {
	int insertSandwich(SandwichDto sandwich);

}
