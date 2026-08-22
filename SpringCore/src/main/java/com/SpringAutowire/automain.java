package com.SpringAutowire;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class automain {
  public static void main(String[] args) {
	  
	 ApplicationContext context = new ClassPathXmlApplicationContext("com/SpringAutowire/Autowire.xml");
	 Emp e = context.getBean("emp1" , Emp.class);
	 System.out.println(e);
}
}
