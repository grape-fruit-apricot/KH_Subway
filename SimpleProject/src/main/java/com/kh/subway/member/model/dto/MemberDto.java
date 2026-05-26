package com.kh.subway.member.model.dto;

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
public class MemberDto {
	
	private Long memNo;
	private String memName;
	private String memPhone;
	private String memAddr;
	private String orderMemo;

}
