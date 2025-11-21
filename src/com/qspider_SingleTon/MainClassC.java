package com.qspider_SingleTon;

public class MainClassC {

	public static void main(String[] args) {
		Connection c1 = Connection.getConnection();
		System.out.println(c1);
		Connection c2 = Connection.getConnection();
		System.out.println(c2);
	}

}
