package com.SpringCi;

public class Certificate {
   String pname;
   public Certificate(String pname) {
       this.pname = pname;	
}
@Override
public String toString() {
	return this.pname;
}
}
