package com.SpringCi;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("com/SpringCi/ci.xml");
		 Person person = (Person)context.getBean("person");
		 System.out.println(person);
		 Addition addd = (Addition)context.getBean("add");
		 addd.doSum();
	}
}
