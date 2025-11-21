package com.qspider_Java_Bean_class;

import java.io.Serializable;

public class Student implements Serializable{
	private String name;
	private double cgpa;
	public String getName()
	{
		return name;
	}
	public void setName(String name)
	{
		this.name = name;
	}
	public double getCgpa()
	{
		return cgpa;
	}
	public void setCgpa(double cgpa)
	{
		this.cgpa = cgpa;
	}
}
