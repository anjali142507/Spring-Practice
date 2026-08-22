package com.SpringCi;

import java.util.List;

import com.SpringCi.Certificate;

public class Person {
     private String pname;
     private int pid;
     private Certificate certi;
     private List<String> list;
     
     public Person(String pname, int pid,Certificate certi, List<String>list) {
	      this.pname = pname;
	      this.pid = pid;
	      this.certi = certi;
	      this.list = list;
	}

	@Override
	public String toString() {
		return this.pname + ":" + this.pid + "{"+ this.certi.pname+"}"+ this.list;
	}
     
}
