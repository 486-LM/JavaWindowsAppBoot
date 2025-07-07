package com.tb.pro.utils;

import java.awt.Color;

import com.tb.pro.Main;

public class LogUtils {

	public static void error(String msg,Class<?> class1,Throwable e) {
		
		Main.logInfoPanel.addLog(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>",Color.red);
		Main.logInfoPanel.addLog(msg+" 所属："+class1.getName(),Color.red);
		
		System.out.println(msg);
		if (e != null) {
			Main.logInfoPanel.addLog("exception："+e.getLocalizedMessage(),Color.red);
			e.printStackTrace();
		}
		Main.logInfoPanel.addLog("<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<",Color.red);
		
	}
	
	public static void error(String msg,Class<?> class1) {
		
		error(msg, class1,null);
		
		
	}
	
	public static void log(String msg,Class<?> class1) {
		
		log(msg,class1, null);
		
	}
	
	public static void log(String msg,Class<?> class1,Throwable e) {
		
		Main.logInfoPanel.addLog(msg,Color.black);
		System.out.println(msg);
		if (e != null) {
			e.printStackTrace();
		}
		
	}
}
