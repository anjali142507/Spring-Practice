package com.AutowireAnnotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Automain {
      public static void main(String[] args) {
    ApplicationContext context = new ClassPathXmlApplicationContext("com/AutowireAnnotation/Autowireann.xml");
    Emp e = context.getBean("emp1", Emp.class);
    System.out.println(e);
	}
}
