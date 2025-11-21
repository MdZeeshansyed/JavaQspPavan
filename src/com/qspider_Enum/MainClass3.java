package com.qspider_Enum;

enum Language{
	ENGLISH, KANNADA, HINDI, TAMIL
}
public class MainClass3 {
	public static void main(String[] args) {
		Language lang = Language.ENGLISH;
		switch(lang) {
		case ENGLISH: System.out.println("I LOVE YOU");
		break;
		case KANNADA: System.out.println(" I LOVE YOU Kannada ");
		break;
		case HINDI: System.out.println("  ");
		break;
		case TAMIL: System.out.println(" ");
		break;
		}
	}
}