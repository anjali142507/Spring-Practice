package com.SpringConfiguration;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Mainmethod {
    public static void main(String[] args) {
       ApplicationContext context = new AnnotationConfigApplicationContext(javaConfig.class);
	  Student st = context.getBean("student" ,Student.class);
	 System.out.println(st);
	 st.Study();
	}
} 
