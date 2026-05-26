package com.kh.subway.member.model.dao;

import org.apache.ibatis.annotations.Mapper;

import com.kh.subway.member.model.dto.MemberDto;

@Mapper
public interface MemberDao {
	int insertMember(MemberDto member);

}
