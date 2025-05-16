package com.tb.pro.utils;

public class LogUtils {

	public static void error(String msg,Class<?> class1,Throwable e) {
		
		String hmsg ="\r\n>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>";
		hmsg += "\r\n"+msg;
		hmsg += "\r\n<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<\r\n";
		log(hmsg, class1,e);
		
		
	}
	
	public static void error(String msg,Class<?> class1) {
		
		String hmsg ="\r\n>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>";
		hmsg += "\r\n"+msg;
		hmsg += "<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<\r\n";
		log(hmsg, class1);
		
		
	}
	
	public static void log(String msg,Class<?> class1) {
		
		log(msg,class1, null);
		
	}
	
	public static void log(String msg,Class<?> class1,Throwable e) {
		
		System.out.println(msg);
		if (e != null) {
			e.printStackTrace();
		}
		
	}
}
