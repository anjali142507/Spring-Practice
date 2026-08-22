package com.StandaloneCollection;

import java.util.List;
import java.util.Map;

public class Person {
    private List<String> frnds;
    private Map<String, Integer> feestructure;
    
	public Map<String, Integer> getFeestructure() {
		return feestructure;
	}

	public void setFeestructure(Map<String, Integer> feestructure) {
		this.feestructure = feestructure;
	}

	public List<String> getFrnds() {
		return frnds;
	}

	public void setFrnds(List<String> frnds) {
		this.frnds = frnds;
	}

	@Override
	public String toString() {
		return "Person [frnds=" + frnds + ", feestructure=" + feestructure + "]";
	}
	
    
}
