package org.world;

import java.util.LinkedList;
import java.util.List;

public class returnl {

	public int m1() {

		return 200;
	}

	public LinkedList<String> m2() {
		LinkedList<String> li = new LinkedList<String>();
		li.add("suriya");
		li.add("Kani");

		return li;
	}

	private List<Integer> m3() {
		List<Integer> l = new LinkedList<Integer>();
		l.add(10);
		l.add(20);
		return l;

	}

	public static void main(String[] args) {

		returnl rl = new returnl();
		int m1 = rl.m1();
		System.out.println(m1);

		LinkedList<String> m2 = rl.m2();
		System.out.println(m2);

		List<Integer> m3 = rl.m3();
		System.out.println(m3);

	}

}
