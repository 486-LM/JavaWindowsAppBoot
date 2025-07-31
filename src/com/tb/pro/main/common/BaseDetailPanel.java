package com.tb.pro.main.common;

import java.util.Map;

import com.tb.pro.main.entity.ComponentsInfo;

public abstract class BaseDetailPanel extends BasePanel{

	public BaseDetailPanel(String instanceName, ComponentsInfo parent, ComponentsInfo box, Boolean followBox) {
		super(instanceName, parent, box, followBox);
	}
	
	public BaseDetailPanel(String instanceName, ComponentsInfo parent, ComponentsInfo box, Boolean followBox,Map<String, Object> parameters) {
		super(instanceName, parent, box, followBox,parameters);
	}

	@Override
	protected void init() {
		super.init();
	}

	@Override
	protected void addCompont() {
		super.addCompont();
		refreshData(getParamenters("id"));
	}
	
	
}
