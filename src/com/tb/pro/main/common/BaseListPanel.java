package com.tb.pro.main.common;

import java.awt.BorderLayout;
import java.util.Map;

import javax.swing.JPanel;

import com.tb.pro.main.common.enums.EnumsComponentsType;
import com.tb.pro.main.entity.ComponentsInfo;
import com.tb.pro.utils.LogUtils;

/**
 * panel 公共父类
 * @author tb
 *
 */
public class BaseListPanel extends BasePanel{

	public BaseListPanel(String instanceName, ComponentsInfo parent, ComponentsInfo box, Boolean followBox) {
		super(instanceName, parent, box, followBox);
		// TODO Auto-generated constructor stub
	}

	@Override
	protected void init() {
		
		jPanel.setLayout(new BorderLayout());
		
	}

	@Override
	protected void addCompont() {
		
		//query panel
		BaseQueryPanel queryPanel = createQueryPanel("queryPanel",thisComponentsInfo,subBoxBasePanel);
		BaseTablePanel tablePanel = createTablePanel("tablePanel",thisComponentsInfo,subBoxBasePanel);
		
		if (queryPanel != null) {
			addSubComponents(queryPanel.thisComponentsInfo, false);
			jPanel.add(queryPanel.getPanel(),BorderLayout.NORTH);
		}else {
			LogUtils.error(thisComponentsInfo,"查询pannel创建失败", this.getClass(),null);
		}
		if (tablePanel != null) {
			addSubComponents(tablePanel.thisComponentsInfo, false);
			jPanel.add(tablePanel.getPanel(),BorderLayout.CENTER);
		}else {
			LogUtils.error(thisComponentsInfo,"表格pannel创建失败", this.getClass(),null);
		}
	}
	
	public BaseTablePanel getTablePanel() {
		
		return (BaseTablePanel) getComponent("tablePanel",EnumsComponentsType.BaseTablePanel,subBoxBasePanel).getBasePanel();
		
	}

	public BaseTablePanel getQueryPanel() {
		
		return (BaseTablePanel) getComponent("queryPanel",EnumsComponentsType.BaseQueryPanel,subBoxBasePanel).getBasePanel();
		
	}
	
	@Override
	public JPanel reloadTableData(Map<String, Object> parameters) {
		return getTablePanel().reloadTableData(parameters);
	}

	protected BaseQueryPanel createQueryPanel(String instanceName, ComponentsInfo parent, ComponentsInfo box) {return null;};
	
	protected BaseTablePanel createTablePanel(String instanceName, ComponentsInfo parent, ComponentsInfo box) {return null;};
}
