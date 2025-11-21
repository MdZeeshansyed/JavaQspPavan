package com.qspider_Java_Bean_class;

public class MainClassS {

	public static void main(String[] args) {
		Student s = new Student();
		s.setName("Joy");
		s.setCgpa(8.4);
		System.out.println("Name : "+ s.getName());
		System.out.println("Cgpa : "+ s.getCgpa());

	}

}
