package com.component;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {
	@Value("${id}")
	private int id;
	
	@Value("${name}")
	private String name;
	@Value("${marks}")
	private float marks;
	
	//create one customized method
	public char getAverage() {
		if(marks>90.0f && marks<100.0f) {
			return 'A';
		}else {
			return 'c';
		}
	}
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public float getMarks() {
		return marks;
	}
	public void setMarks(float marks) {
		this.marks = marks;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", marks=" + marks + "]";
	}
	
	
	

}
