package org.world;

import java.util.LinkedHashMap;
import java.util.Map;

public class C {
	public static void main(String[] args) {
		
		// 1D with header
		
		Map<String, String> emp = new LinkedHashMap<String, String>();
		emp.put("name", "chan");
		emp.put("email", "chan@gmail.com");
		emp.put("course", "java");
		
		String string = emp.get("email");
		System.out.println(string);

		
	}

}
