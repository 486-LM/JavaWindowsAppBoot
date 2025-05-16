package com.tb.pro.main.base;

import javax.swing.JFrame;

import com.tb.pro.Main;
import com.tb.pro.main.common.BasePanel;
import com.tb.pro.main.sys.LogInfoPanel;

/**
 * 顶部菜单窗口
 * @author tb
 *
 */
public class BottomPanel extends BasePanel{
	
	
	public BottomPanel(JFrame parent) {
		super(parent);
		// TODO Auto-generated constructor stub
	}

	protected void init() {
		
		setBorder();
		
	}
	
	protected void addCompont() {
		
		LogInfoPanel log = (LogInfoPanel) Main.logInfoPanel.bp;
		this.jPanel.add(log.jScrollPane);
		this.jPanel.repaint();
	}

	@Override
	protected void addListener() {
		
	}
}
