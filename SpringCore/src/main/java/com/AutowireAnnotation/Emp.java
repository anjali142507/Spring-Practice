package com.AutowireAnnotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class Emp {
	
    private Address add;

	public Address getAdd() {
		return add;
	}

	@Autowired 
	@Qualifier("address")
	public void setAdd(Address add) {
		this.add = add;
		System.out.println("setter calling");
	}

	public Emp() {
		super();
		System.out.println("constructor calling");
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Emp [add=" + add + "]";
	}
}
