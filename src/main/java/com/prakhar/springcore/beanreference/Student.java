package com.prakhar.springcore.beanreference;

import java.util.List;

public class Student {

	List<String> data;

	public Student() {
		super();
	}

	public List<String> getData() {
		return data;
	}

	public void setData(List<String> data) {
		this.data = data;
	}

	@Override
	public String toString() {
		return "Student [data=" + data + "]";
	}
	
	
}
