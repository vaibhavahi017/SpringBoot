package com.component;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@Data
public class Student {
	@Autowired
	private IPLTeam team;
	
	@Value("${name}")
	private String  name;
	@Value("${id}")
	private int id;
	@Value("${adress}")
	private String address;

}
