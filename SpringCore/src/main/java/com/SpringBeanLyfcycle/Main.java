package com.SpringBeanLyfcycle;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
  public static void main(String[] args) {
	 AbstractApplicationContext context = new ClassPathXmlApplicationContext("com/SpringBeanLyfcycle/BeanLyf.xml");
	 Samosa sa = (Samosa)context.getBean("sam");
	 System.out.println(sa);
	 
	 //registering shutdown hook
	 context.registerShutdownHook();
	 System.out.println("*****************************");
	 Pepsi p = (Pepsi)context.getBean("pep");
	 System.out.println(p);
	 
	 System.out.println("*****************************");
	 Biscuit vishkikit = (Biscuit) context.getBean("bis");
	 System.out.println(vishkikit);
	 
	 
}
}
