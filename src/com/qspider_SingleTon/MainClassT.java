package com.qspider_SingleTon;

public class MainClassT {
	public static void main(String[] args) {
		Table  t1 = Table.getTable();
		System.out.println(t1);
		Table  t2 = Table.getTable();
		System.out.println(t2);
		Table  t3 = Table.getTable();
		System.out.println(t3);
	}
}