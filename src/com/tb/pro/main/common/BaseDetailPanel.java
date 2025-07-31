package com.tb.pro.main.common;

import com.tb.pro.main.entity.ComponentsInfo;

public abstract class BaseDetailPanel extends BasePanel{

	public BaseDetailPanel(String instanceName, ComponentsInfo parent, ComponentsInfo box, Boolean followBox) {
		super(instanceName, parent, box, followBox);
	}

	@Override
	protected void init() {
		super.init();
		//this.jPanel.setLayout(new BoxLayout(this.jPanel, BoxLayout.Y_AXIS));
	}
	
}
