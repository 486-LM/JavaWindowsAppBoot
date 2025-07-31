package com.tb.pro.main.base;

import java.awt.CardLayout;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import com.tb.pro.main.common.BasePanel;
import com.tb.pro.main.common.enums.EnumsComponentsType;
import com.tb.pro.main.entity.ComponentsInfo;
import com.tb.pro.main.sys.MainViewPanel;
import com.tb.pro.models.sys.view.OfficeListPanel;
import com.tb.pro.models.sys.view.UserListPanel;
import com.tb.pro.models.testFileDB.view.TestFileDBListPanel;
import com.tb.pro.utils.LogUtils;

/**
 * 右侧数据窗口
 * @author tb
 *
 */
public class RightPanel extends BasePanel{

	public RightPanel(String instanceName, ComponentsInfo parent, ComponentsInfo box, Boolean followBox) {
		super(instanceName, parent, box, followBox);
		// TODO Auto-generated constructor stub
	}

	@Override
	protected void init() {

		jPanel.setLayout(new CardLayout());
		
	}

	@Override
	protected void addCompont() {

		//将面板加入到右侧内容面板中
		addSubComponents(new MainViewPanel("MainViewPanel",thisComponentsInfo,thisComponentsInfo,false).thisComponentsInfo,true);
		addSubComponents(new UserListPanel("UserListPanel",thisComponentsInfo,thisComponentsInfo,false).thisComponentsInfo,true);
		addSubComponents(new OfficeListPanel("OfficeListPanel",thisComponentsInfo,thisComponentsInfo,false).thisComponentsInfo,true);
		addSubComponents(new TestFileDBListPanel("TestFileDBListPanel",thisComponentsInfo,thisComponentsInfo,false).thisComponentsInfo,true);

		jPanel.repaint();
	}

	public void changePanel(String instanceName) {
		
		EnumsComponentsType enumsComponentsType = EnumsComponentsType.BaseListPanel;
		
		if (StringUtils.equals(instanceName, "MainViewPanel")) {
			enumsComponentsType = EnumsComponentsType.BasePanel;
		}
		ComponentsInfo tcomponentsInfo = getComponent(instanceName,enumsComponentsType,subBoxBasePanel);
		if (tcomponentsInfo == null) {
			LogUtils.error(thisComponentsInfo, "未找到该数据面板："+instanceName, this.getClass(),null);
			return;
		}
		LogUtils.log(tcomponentsInfo,"切换数据面板", this.getClass());
		
		if (StringUtils.isBlank(instanceName)) {
			LogUtils.error(thisComponentsInfo, "pannelName 未空！", this.getClass(),null);
			return;
		}
		
		List<ComponentsInfo> subComponentsInfos = thisComponentsInfo.getSubCompoentsInfoList();
		
		for (int i = 0; i < subComponentsInfos.size(); i++) {
			ComponentsInfo componentsInfo = subComponentsInfos.get(i);
			String name = componentsInfo.getName();
			
			if (StringUtils.equals(name, instanceName)) {
				//要切换的面板
				componentsInfo.getBasePanel().getPanel().repaint();
				componentsInfo.getBasePanel().getPanel().setVisible(true);
				
			}else componentsInfo.getBasePanel().getPanel().setVisible(false);
		}

		jPanel.repaint();
	}
	
}
