package com.SpringJdbcProgram;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

import com.google.protobuf.Int32ValueOrBuilder;
import com.mysql.cj.x.protobuf.MysqlxCrud.Insert;
import com.spring.entities.Student;
import com.springjdbc.dao.StudentDao;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "My Program Started..." );
        ApplicationContext context = new ClassPathXmlApplicationContext("resources/config.xml");
        
        StudentDao stddaoDao = context.getBean("studentdao",StudentDao.class);
        //INSERT
//        Student student = new Student();
//        student.setId(777);
//        student.setName("Anjaliiii");
//        student.setAddress("Mandsaur");
//        
//        int res = stddaoDao.insert(student);
//        System.out.println(res);
        
        //UPDATE
//        Student student = new Student();
//        student.setId(777);
//        student.setAddress("Japan");
//        student.setName("Doraemon");
//        
//        int res = stddaoDao.update(student);
//        System.out.println(res);
        
        //DELETE
        //first way
//        Student student = new Student();
//        student.setId(777);
//        student.setId(6);
        
//        int res = stddaoDao.delete(student);
           //2nd way
//        
//        int res = stddaoDao.delete(777);
//        
//        System.out.println(res);
        
//        Student std = stddaoDao.getStudent(101);
//        System.out.println(std);
          
         List<Student>list = stddaoDao.getAll();
         for(Student s:list) {
        	 System.out.println(s);
         }
        
    }
}
