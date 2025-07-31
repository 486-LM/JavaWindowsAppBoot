package com.tb.pro.main.base;

import java.awt.BorderLayout;

import com.tb.pro.main.common.BasePanel;
import com.tb.pro.main.entity.ComponentsInfo;

/**
 * 左侧菜单窗口
 * @author tb
 *
 */
public class LeftPanel extends BasePanel{
	
	public LeftPanel(String instanceName, ComponentsInfo parent, ComponentsInfo box, Boolean followBox) {
		super(instanceName, parent, box, followBox);
		// TODO Auto-generated constructor stub
	}

	@Override
	protected void init() {
		
		jPanel.setLayout(new BorderLayout());
		
	}

	@Override
	protected void addCompont() {
		
		menuPanel menuPanel = new menuPanel("menu",thisComponentsInfo,thisComponentsInfo,true);
		addSubComponents(menuPanel.thisComponentsInfo,true);
	}
	
}
