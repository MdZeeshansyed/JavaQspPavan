package com.qspider_Java_Bean_class;

public class MainClassE {

	public static void main(String[] args) {
		Employee  e1 = new Employee();
		e1.setId(101);
		e1.setCtc(4.5);
		System.out.println(e1.getCtc());
		System.out.println(e1.getId());
	}

}
