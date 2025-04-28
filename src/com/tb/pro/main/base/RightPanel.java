package com.tb.pro.main.base;

import java.awt.CardLayout;
import java.util.Iterator;
import java.util.Set;

import javax.swing.JPanel;

import org.apache.commons.lang.StringUtils;

import com.tb.pro.common.BasePanel;

/**
 * 右侧数据窗口
 * @author tb
 *
 */
public class RightPanel extends BasePanel{
	
	public RightPanel(Object parent) {
		super(parent);
		// TODO Auto-generated constructor stub
	}

	@Override
	protected void init() {

		jPanel.setLayout(new CardLayout());
		
	}

	@Override
	protected void addCompont() {
		
		/*
		 * if (Constant.DB.beFileDB()) {
		 * 
		 * TestFileDBListPanel testFileDBListPanel = new TestFileDBListPanel(this);
		 * setComponent(TestFileDBListPanel.pannelName, testFileDBListPanel); JPanel
		 * tfdPanel = testFileDBListPanel.getPanel(); jPanel.add(tfdPanel);
		 * 
		 * }else {
		 * 
		 * UserListPanel userListPanel = new UserListPanel(this);
		 * setComponent(UserListPanel.pannelName, userListPanel); JPanel ulPanel =
		 * userListPanel.getPanel();
		 * 
		 * OfficeListPanel officeListPanel = new OfficeListPanel(this);
		 * setComponent(OfficeListPanel.pannelName, officeListPanel); JPanel olPanel =
		 * officeListPanel.getPanel();
		 * 
		 * jPanel.add(ulPanel); jPanel.add(olPanel); }
		 */

		jPanel.repaint();
	}

	public void changePanel(String panelName) {
		
		if (StringUtils.isBlank(panelName)) {
			showMessage("panelName 为空");
			return;
		}
		if (components == null) {
			showMessage("rightPanel中的没有数据视图面板");
			return;
		}
		if (!components.containsKey(panelName)) {
			showMessage("未找到名称为："+panelName+"的数据面板");
			return;
		}
		
		Set<String> keys = components.keySet();
		Iterator<String> tIterator = keys.iterator();
		
		BasePanel panel = null;
		while (tIterator.hasNext()) {
			
			String key = tIterator.next();
			panel = (BasePanel) components.get(key);
			
			if (panelName.equals(key)) {
				panel.getPanel().repaint();
				panel.getPanel().setVisible(true);
				
			}else panel.getPanel().setVisible(false);
			
		}

		jPanel.repaint();
	}

	public void changePanel(String panelName,BasePanel panel) {
		
		if (StringUtils.isBlank(panelName)) {
			showMessage("panelName 为空");
			return;
		}
		setComponent(panelName, panel);
		jPanel.add(panel.getPanel());

		jPanel.repaint();
	}

	@Override
	public JPanel reloadData() {
		
		return jPanel;
	}
	
}
