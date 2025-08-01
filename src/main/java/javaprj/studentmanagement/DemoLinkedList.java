package javaprj.studentmanagement;

import java.util.LinkedList;

public class DemoLinkedList {
	public static void main(String[] args) {
		LinkedList<String> l= new LinkedList<String>();
		l.add("Joe");
		l.add("Steve");
		l.addFirst("Bob");
		l.addLast("Mahek");
		System.out.println(l);
	}
	
}
