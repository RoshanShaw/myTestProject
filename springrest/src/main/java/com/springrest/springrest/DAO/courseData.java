package com.springrest.springrest.DAO;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springrest.springrest.entity.courses;

public interface courseData extends JpaRepository<courses,Long> {

}
