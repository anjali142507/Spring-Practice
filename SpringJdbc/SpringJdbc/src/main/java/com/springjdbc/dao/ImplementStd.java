package com.springjdbc.dao;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import com.spring.entities.Student;

public class ImplementStd implements StudentDao{
   
	private JdbcTemplate jdbcTemplate;
	
	public JdbcTemplate getJdbcTemplate() {
		return jdbcTemplate;
	}

	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	public int insert(Student std) {
		//insert
		String query ="Insert into Student(id, name, city)values(?,?,?)";
		int r = this.jdbcTemplate.update(query, std.getId(),std.getName(),std.getAddress());
		return r;
	}
	public int update(Student std) {
		String query = "Update Student set name = ?, city = ? where id = ?";
		int r = this.jdbcTemplate.update(query , std.getName(), std.getAddress(), std.getId());
		return r;
	}
	public int delete(int StudentId) {
		String query = "Delete from Student where id = ?";
		int r = this.jdbcTemplate.update(query , StudentId);
		return r;
	}
	

	public Student getStudent(int StudentId) {
		String query = "Select * from Student where id =?";
		RowMapper<Student> rowMapper = new RowMapperImpl();
		Student student = this.jdbcTemplate.queryForObject(query, rowMapper, StudentId);
		return student;
	}
	
	public List<Student> getAll() {
		String query = "Select * from student";
		 List<Student> list = this.jdbcTemplate.query(query , new RowMapperImpl());
		 return list;
	}

}
