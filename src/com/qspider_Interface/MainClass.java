package com.qspider_Interface;

interface Delta
{
	void help();
	void play();
}
class Example implements Delta
{
	@Override
	public void help()
	{
		System.out.println("Executing help()........");
	}
	@Override
	public void play()
	{
		System.out.println("Executing play()........");
	}
}
public class MainClass {
	public static void main(String[] args) {
		Delta obj = new Example();
		obj.play();
		obj.help();
	}
}
