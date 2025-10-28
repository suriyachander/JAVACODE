package org.world;

import java.util.ArrayList;
import java.util.List;

public class B {
	public static void main(String[] args) {
		
		// 2D without header
		List<ArrayList<String>> emp = new ArrayList<ArrayList<String>>();
		
		ArrayList<String> a1 = new ArrayList<String>();
		a1.add("suri");
		a1.add("suri@gmail.com");
		a1.add("java");
		
		ArrayList<String> a2 = new ArrayList<String>();
		a2.add("chan");
		a2.add("chan@gmail.com");
		a2.add("sql");
		
		ArrayList<String> a3 = new ArrayList<String>();
		a3.add("mani");
		a3.add("mani@gmail.com");
		a3.add("Ruby");
		
		ArrayList<String> a4 = new ArrayList<String>();
		a4.add("kumar");
		a4.add("kumar@gmail.com");
		a4.add("C++");
		
		emp.add(a1);
		emp.add(a2);
		emp.add(a3);
		emp.add(a4);
		
		ArrayList<String> arrayList = emp.get(2);
		String string = arrayList.get(2);
		System.out.println(string);
		
		
	}

}
