package com.SpringEL;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Demo {
	
	@Value("#{20+47}")
  private int x;
	@Value("#{30+39}")
  private int y;
	@Value("#{T(java.lang.Math).sqrt(144)}")
  private double z;	
	@Value("#{T(java.lang.Math).PI}")
	private double pi;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	@Value("#{new java.lang.String('Java Developer')}")
	private String name;
	
	@Value("#{8>7}")
	private boolean bool;
public double getPi() {
		return pi;
	}
	public void setPi(double pi) {
		this.pi = pi;
	}
public int getX() {
	return x;
}
public double getZ() {
	return z;
}
public void setZ(double z) {
	this.z = z;
}
public void setX(int x) {
	this.x = x;
}
public int getY() {
	return y;
}
public void setY(int y) {
	this.y = y;
}
@Override
public String toString() {
	return "Demo [x=" + x + ", y=" + y + ", z=" + z + ", pi=" + pi + ", name=" + name + ",bool=" + bool + "]";
}
}
