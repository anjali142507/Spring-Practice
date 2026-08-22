package com.StandaloneCollection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String[] args) {
	  ApplicationContext context = new ClassPathXmlApplicationContext("com/StandaloneCollection/stdalone.xml");
	  Person p = context.getBean("p1", Person.class);
	  System.out.println(p);
	  System.out.println(p.getFrnds().getClass().getName());
	  System.out.println("------------------------");
	  System.out.println(p.getFeestructure());
	  System.out.println(p.getFeestructure().getClass().getName());
	  
	}
}
