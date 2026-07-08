package com.prakhar.springcore.beanreference;

import java.util.List;
import java.util.Map;

public class CourseDetails {

	private List<Duration> duration;
	private Map<Student, Course> details;
	public CourseDetails() {
		super();
	}
	public CourseDetails(List<Duration> duration, Map<Student, Course> details) {
		super();
		this.duration = duration;
		this.details = details;
	}
	public List<Duration> getDuration() {
		return duration;
	}
	public void setDuration(List<Duration> duration) {
		this.duration = duration;
	}
	public Map<Student, Course> getDetails() {
		return details;
	}
	public void setDetails(Map<Student, Course> details) {
		this.details = details;
	}
	@Override
	public String toString() {
		return "CourseDetails [duration=" + duration + ", details=" + details + "]";
	}
	
	
}
