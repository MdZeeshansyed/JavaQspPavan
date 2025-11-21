package com.qspider_Interface;

class P
{
	public void play()
	{
		System.out.println("Executing play()........");
	}
}

interface Q
{
	void play();
}

class R extends P implements Q
{
	
}

public class MainClassExtra {
	public static void main(String[] args) {
		R obj = new R();
		obj.play();
	}
}
