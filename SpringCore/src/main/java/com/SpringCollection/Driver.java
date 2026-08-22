package com.SpringCollection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
		ApplicationContext context = new    ClassPathXmlApplicationContext("configuration/collection.xml");
		Employee em = (Employee)context.getBean("emp");
		System.out.println(em.getName());
		System.out.println(em.getPhone());
		System.out.println(em.getAddress());
		System.out.println(em.getCourses());
		System.out.println(em.getProps());
		
		
	}

}
