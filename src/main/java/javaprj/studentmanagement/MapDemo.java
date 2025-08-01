package javaprj.studentmanagement;

import java.util.HashMap;

public class MapDemo {

	public static void main(String[] args) {
		HashMap<Integer,String> books=new HashMap<Integer,String>();
		books.put(1, "python");
		books.put(10, "java");
		books.put(11, "C");
		System.out.println(books);

	}

}
