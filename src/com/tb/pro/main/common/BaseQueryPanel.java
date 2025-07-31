package com.tb.pro.main.common;

import java.awt.BorderLayout;
import java.awt.Dimension;

import org.apache.commons.lang3.StringUtils;

import com.tb.pro.main.entity.ComponentsInfo;

public abstract class BaseQueryPanel extends BasePanel{

	private boolean showAddButton;

	public BaseQueryPanel(String instanceName, ComponentsInfo parent, ComponentsInfo box, Boolean followBox) {
		super(instanceName, parent, box, followBox);
	}
	
	@Override
	protected void init() {
		super.init();
		//jPanel.setPreferredSize(new Dimension(width, height));
		showAddButton = true;
	}



	@Override
	protected void addCompont() {
		super.addCompont();
		
		addNormalButtonFieldComponent("query", "查询");
		
		if (showAddButton) {

			addNormalButtonFieldComponent("add", "添加");
			
		}else {
			
		}
	}

	@Override
	protected void buttonClick(String name, Object value) {
		if (StringUtils.equals(name, "query")) {
			refreshParameters();
			queryButtonClick(name, value);
		}else if (StringUtils.equals(name, "add")) {
			addButtonClick(name, value);
		}
	}

	/**
	 * 是否显示新增按钮
	 * @param showAddButton
	 */
	public void setShowAddButton(boolean showAddButton) {
		this.showAddButton = showAddButton;
	}
	
	protected void queryButtonClick(String name, Object value) {}
	
	protected void addButtonClick(String name, Object value) {}
}
