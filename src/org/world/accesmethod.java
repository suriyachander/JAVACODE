package org.world;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class accesmethod {
	
	public void m1(int a,int b) {
System.out.println(a);
System.out.println(b);
	}
	
	public void m2(ArrayList<String> ar) {

	}
	public void m3(Map<Integer, String> map) {

	}
	
	public static void main(String[] args) {
		
		accesmethod as = new accesmethod();
		
		as.m1(10,20);
		
    ArrayList<String> ass = new ArrayList<String>();
    ass.add("suri");
    ass.add("Nisha");
    System.out.println(ass);
    
    Map<Integer, String> ma = new HashMap<Integer, String>();
    ma.put(10, "Name");
    ma.put(20, "phone");
    System.out.println(ma);
		
		
	}
	

}
