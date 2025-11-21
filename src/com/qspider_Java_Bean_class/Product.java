package com.qspider_Java_Bean_class;

import java.io.Serializable;

public class Product implements Serializable{
	
		private int pid;
		private double price;
		private float rating;
		public int getPid() 
		{
			return pid;
		
		}
		public void setPid(int pid) 
		{
			this.pid = pid;
		
		}
		public double getPrice()
		{
			return price;
		}
		public void setPrice(double price)
		{
			this.price = price;
		}
		public float getRating()
		{
			return rating;
		}
		public void setRating (float rating)
		{
			this.rating = rating;
		}
}
