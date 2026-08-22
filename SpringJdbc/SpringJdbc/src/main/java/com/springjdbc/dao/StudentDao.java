package com.springjdbc.dao;

import java.util.List;

import com.spring.entities.Student;

public interface StudentDao {
	public int insert(Student std);
	public int update(Student std);
	public int delete(int StudentId);
	public Student getStudent(int StudentId);
    public List<Student> getAll();
}
