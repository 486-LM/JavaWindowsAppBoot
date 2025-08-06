package com.tb.pro.utils;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JLabel;

import com.tb.pro.Main;
import com.tb.pro.main.common.BaseDialog;
import com.tb.pro.main.common.BasePanel;
import com.tb.pro.main.entity.ComponentsInfo;
import com.tb.pro.main.sys.LogInfoPanel;

public class LogUtils {

	public static void error(ComponentsInfo componentsInfo,String msg,Class<?> class1,Throwable e) {
		
		BaseDialog.showMessage(msg);
		
		wrang(componentsInfo, msg, class1, e);
	}
	
	public static void wrang(String msg,Class<?> class1) {
		wrang(null, msg, class1, null);
	}
	
	public static void wrang(ComponentsInfo componentsInfo,String msg,Class<?> class1,Throwable e) {
		
		if (componentsInfo != null) {
			String instanceName = BasePanel.getInstaceName(componentsInfo);
			String belongTo = BasePanel.getInstaceName(componentsInfo.getParent());
			msg = msg+" \r\n\t\t\t 名称："+instanceName+" \r\n\t\t\t 所属："+belongTo;
		}
		
		Main.getMain().logInfoPanel.addLog(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>",Color.red);
		Main.getMain().logInfoPanel.addLog(msg+" 所属："+class1.getName(),Color.red);
		
		new Exception(msg).printStackTrace();
		System.out.println(msg);
		if (e != null) {
			Main.getMain().logInfoPanel.addLog("exception："+e.getLocalizedMessage(),Color.red);
			e.printStackTrace();
		}
		Main.getMain().logInfoPanel.addLog("<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<",Color.red);
		
	}
	
	public static void error(ComponentsInfo componentsInfo,String msg,Class<?> class1) {
		
		error(componentsInfo, msg, class1,null);
		
	}
	
	public static void error(String msg,Class<?> class1,Throwable e) {
		
		error(null ,msg, class1,e);
		
	}
	
	public static void error(String msg,Class<?> class1) {
		
		error(msg, class1,null);
		
		
	}
	
	public static void log(String msg,Class<?> class1) {
		
		log(msg,class1, null);
		
	}
	

	public static void log(ComponentsInfo componentsInfo,String message,Class<?> class1) {
		
		String instanceName = BasePanel.getInstaceName(componentsInfo);
		String belongTo = BasePanel.getInstaceName(componentsInfo.getParent());
		log(message+" \r\n\t\t\t 名称："+instanceName+" \r\n\t\t\t 所属："+belongTo,class1, null);
		
	}
	
	public static void log(String msg,Class<?> class1,Throwable e) {

		System.out.println(msg);
		LogInfoPanel logInfoPanel = Main.getMain().logInfoPanel;
		if (logInfoPanel != null) {
			logInfoPanel.addLog(msg, Color.black);//.addLog(msg,Color.black);
		}
		if (e != null) {
			e.printStackTrace();
		}
		
	}
	
	public static JLabel getTestLabel(String message) {

		JLabel bl1=new JLabel(">>>>>>>>>>>>>>>>>>>>test----【"+message+"】<<<<<<<<<<<<<<<<<<<<<<<<");
		bl1.setFont(new Font("宋体",Font.BOLD,15));
		bl1.setForeground(Color.pink);
		return bl1;
	}
}
