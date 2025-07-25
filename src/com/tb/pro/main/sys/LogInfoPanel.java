package com.tb.pro.main.sys;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JLabel;

import com.tb.pro.main.common.BaseDetailPanel;
import com.tb.pro.main.entity.ComponentsInfo;

/**
 * 登录表单
 * @author tb
 *
 */
public class LogInfoPanel extends BaseDetailPanel{
	
	
	

	public LogInfoPanel(String instanceName, ComponentsInfo parent, ComponentsInfo box, boolean followBox) {
		super(instanceName, parent, box, followBox);
		// TODO Auto-generated constructor stub
	}



	@Override
	protected void init() {
		super.init();
	}



	public void addLog(String msg,Color color) {
		
		JLabel bl1=new JLabel(msg);
		bl1.setFont(new Font("宋体",Font.BOLD,15));
		bl1.setForeground(color);
		jPanel.add(bl1);
		dialogRepaint();
		
	}
	
	public void dialog() {
		dialogOpen("日志面板", 480, 750, thisComponentsInfo,true,false);
	}

	@Override
	protected void dialogClosing() {
		
		//showMessage("点击了关闭");
		//System.exit(0);
	}
}
