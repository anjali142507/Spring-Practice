package com.SpringBeanLyfcycle;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

public class Biscuit {
  private String flavour;

public String getFlavour() {
	return flavour;
}

public void setFlavour(String flavour) {
	this.flavour = flavour;
}

public Biscuit() {
	super();
	// TODO Auto-generated constructor stub
}

@Override
public String toString() {
	return "Biscuit [flavour=" + flavour + "]";
}
@PostConstruct
public void start() {
	System.out.println("Staring method");
}
@PreDestroy
public void end() {
	System.out.println("Ending method");
}
}
