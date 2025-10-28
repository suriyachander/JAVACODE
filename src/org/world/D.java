package org.world;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

public class D {
	
	public static void main(String[] args) {
		
		// 2D With Header
		
		List<LinkedHashMap<String ,String>> emp = new ArrayList<>();
		LinkedHashMap<String, String> m1 = new LinkedHashMap<String, String>();
		m1.put("name", "suriya");
		m1.put("email", "suriya@gmail.com");
		m1.put("course", "java");
		
		LinkedHashMap<String, String> m2 = new LinkedHashMap<String, String>();
		m2.put("name", "chan");
		m2.put("email", "chan@gmail.com");
		m2.put("course", "SQL");
		
		LinkedHashMap<String, String> m3 = new LinkedHashMap<String, String>();
		m3.put("name", "mani");
		m3.put("email", "mani@gmail.com");
		m3.put("course", "selenium");
		
		LinkedHashMap<String, String> m4 = new LinkedHashMap<String, String>();
		m4.put("name", "bala");
		m4.put("email", "bala@gmail.com");
		m4.put("course", "Ruby");
		
		emp.add(m1);
		emp.add(m2);
		emp.add(m3);
		emp.add(m4);
		
		LinkedHashMap<String,String> ou = emp.get(2);
		String string = ou.get("email");
		System.out.println(string);

		
		
		
	}
	
	

}
