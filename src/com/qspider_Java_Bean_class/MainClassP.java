package com.qspider_Java_Bean_class;

public class MainClassP {

	public static void main(String[] args) {
		Product p = new Product();
		p.setPid(4334);
		p.setPrice(567);
		p.setRating(4.8f);
		System.out.println("Id : "+ p.getPid());
		System.out.println("Price : "+ p.getPrice());
		System.out.println("Rating : "+ p.getRating());
	}

}
