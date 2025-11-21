package com.Qspider_Abstraction;

public class MainClassH {

	public static void main(String[] args) {
		HotstarFree hs1 = new HotstarFree();
		Content_ManagerH.accessContent(hs1);
		
		HotstarVip hs2 = new HotstarVip();
		Content_ManagerH.accessContent(hs2);
		
		HotstarPremium hs3 = new HotstarPremium();
		Content_ManagerH.accessContent(hs3);
	}

}
