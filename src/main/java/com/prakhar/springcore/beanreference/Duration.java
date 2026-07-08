package com.prakhar.springcore.beanreference;

import java.util.Map;

public class Duration {

	Map<String, Integer> value;

	public Duration() {
		super();
	}

	public Map<String, Integer> getValue() {
		return value;
	}

	public void setValue(Map<String, Integer> value) {
		this.value = value;
	}

	@Override
	public String toString() {
		return "Duration [value=" + value + "]";
	}

	
	
	
}
