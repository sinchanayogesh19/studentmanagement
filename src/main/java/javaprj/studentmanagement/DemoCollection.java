package javaprj.studentmanagement;

import java.util.ArrayList;

public class DemoCollection {

	public static void main(String[] args) {
		ArrayList<Integer> num = new ArrayList<Integer>();
		num.add(100);
		num.add(20);
		num.add(45);
		num.add(56);
		System.out.println(num);
		System.out.println(num.get(2));
		num.addFirst(1);
		System.out.println(num);
		num.addLast(40);
		System.out.println(num);
		num.add(5, 23);
		System.out.println(num);
		num.remove(5);
		System.out.println(num);
	}

}
