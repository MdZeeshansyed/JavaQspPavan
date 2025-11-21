package com.qspider_Interface;

public class MainClassLanguage {

	public static void main(String[] args) {
		English e = new English();
		Kannada k = new Kannada();
		Hindi h = new Hindi();
		
		GoogleTranslator.translator(e, k);
		GoogleTranslator.translator(k, h);
		GoogleTranslator.translator(h, e);

	}

}
