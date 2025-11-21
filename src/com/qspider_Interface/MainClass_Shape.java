package com.qspider_Interface;

public class MainClass_Shape {
	public static void main(String[] args) {
		Circle c = new Circle();
		ShapeToolKit.drawShape(c);
		
		Square s = new Square();
		ShapeToolKit.drawShape(s);
		
		Triangle t = new Triangle();
		ShapeToolKit.drawShape(t);
	}
}
