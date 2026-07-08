package com.prakhar.springcore.beanreference;

import java.util.Set;

public class Course {
	
	Set<String> courseName;

	public Course() {
		super();
	}

	public Set<String> getCourseName() {
		return courseName;
	}

	public void setCourseName(Set<String> courseName) {
		this.courseName = courseName;
	}

	@Override
	public String toString() {
		return "Course [courseName=" + courseName + "]";
	}
	
	

}
