package com.tb.pro.main.common;

import java.awt.Color;

import javax.swing.BoxLayout;

import com.tb.pro.main.entity.ComponentsInfo;

public class BaseDetailPanel extends BasePanel{

	public BaseDetailPanel(String instanceName, ComponentsInfo parent, ComponentsInfo box, boolean followBox) {
		super(instanceName, parent, box, followBox);
	}

	@Override
	protected void init() {
		super.init();

		//默认的初始化
		jPanel.setLayout(new BoxLayout(jPanel,BoxLayout.PAGE_AXIS));
		jPanel.setSize(500, 500);
		jPanel.setBackground(Color.red);
	}
	
}
