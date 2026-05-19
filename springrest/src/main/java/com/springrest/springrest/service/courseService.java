package com.springrest.springrest.service;

import java.util.List;

import com.springrest.springrest.entity.courses;

public interface courseService {

	public List<courses> getAllCourses();
	
	public courses createNewCourse(courses c);
	
	public courses getCourseById(long id);
	
	public courses updateCourseById(long id , courses c);
	
	public void deleteCourseById(long id);
}
