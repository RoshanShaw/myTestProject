package com.springrest.springrest.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.springrest.springrest.entity.courses;
import com.springrest.springrest.impl.courseServiceImpl;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class MyController {

	@Autowired
	private courseServiceImpl impl;
	
	@GetMapping("/courses")
	public List<courses> getAllCourses()
	{
		List<courses> c=impl.getAllCourses();
		return c;
		
	}
	
	@PostMapping("/courses")
	public courses createNewCourse(@RequestBody courses c)
	{
		courses newcourse=impl.createNewCourse(c);
		return newcourse;
	}
	
	@GetMapping("/course/{courseId}")
	public courses getCourseById(@PathVariable Long courseId)
	{
		courses course=impl.getCourseById(courseId);
		return course;
	}
	
	@PutMapping("/course/{courseId}")
	public courses updateCourseById(@PathVariable long courseId,@RequestBody courses c)
	{
		courses updatedCourse=impl.updateCourseById(courseId, c);
		return updatedCourse;
	}
	
	@DeleteMapping("/course/{courseId}")
	public String deleteCourseById(@PathVariable long courseId)
	{
	    impl.deleteCourseById(courseId);
		return "Course Id "+courseId+" deleted";
	}
}
