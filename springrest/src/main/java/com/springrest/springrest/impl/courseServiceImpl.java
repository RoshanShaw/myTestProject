package com.springrest.springrest.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springrest.springrest.DAO.courseData;
import com.springrest.springrest.entity.courses;
import com.springrest.springrest.service.courseService;
@Service
public class courseServiceImpl implements courseService {
 
	@Autowired
	private courseData repo;
	
	
	@Override
	public List<courses> getAllCourses() {
		
		List<courses> allcourse=repo.findAll();
		
		return allcourse;
	}
	@Override
	public courses createNewCourse(courses c) {
		repo.save(c);
		return c;
	}
	@Override
	public courses getCourseById(long id) {
		courses getCourseById= repo.findById(id).orElseThrow(()-> new RuntimeException("course not found!"));
		return getCourseById;
		
	}
	@Override
	public courses updateCourseById(long id , courses c) {
		courses updateCourse=repo.findById(id).orElseThrow(()-> new RuntimeException("course not found"));
		
		if (updateCourse!=null)
		{
			updateCourse.setDescription(c.getDescription());
			updateCourse.setDetails(c.getDetails());
			updateCourse.setTitle(c.getTitle());
		}
		repo.save(updateCourse);
		return updateCourse;
	}
	@Override
	public void deleteCourseById(long id) {
		repo.deleteById(id);
	}

}
