package com.tb.pro.main.common;

import java.awt.BorderLayout;

import javax.swing.JPanel;

import com.tb.pro.utils.LogUtils;

/**
 * panel 公共父类
 * @author tb
 *
 */
public class BaseListPanel extends BasePanel{
	
	public BaseListPanel(Object parent) {
		super(parent);
	}

	@Override
	protected void init() {
		
		jPanel.setLayout(new BorderLayout());
		
	}

	@Override
	protected void addCompont() {
		
		//query panel
		BaseQueryPanel queryPanel = createQueryPanel(this);
		BaseTablePanel tablePanel = createTablePanel(this);
		
		if (queryPanel != null) {
			jPanel.add(queryPanel.getPanel(),BorderLayout.NORTH);
			setComponent("queryPanel", queryPanel);
		}else {
			LogUtils.error("查询pannel创建失败", this.getClass());
		}
		if (tablePanel != null) {
			jPanel.add(tablePanel.getPanel(),BorderLayout.CENTER);
			setComponent("tablePanel", tablePanel);
		}else {
			LogUtils.error("表格pannel创建失败", this.getClass());
		}
	}
	
	public BaseTablePanel getTablePanel() {
		
		return (BaseTablePanel) getComponent("tablePanel");
		
	}
	
	@Override
	protected JPanel reloadData() {
		return getTablePanel().reloadData();
	}

	protected BaseQueryPanel createQueryPanel(Object parent) {return null;};
	
	protected BaseTablePanel createTablePanel(Object parent) {return null;};
}
