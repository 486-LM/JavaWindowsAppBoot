package com.tb.pro.main.common;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.lang.reflect.InvocationTargetException;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JButton;

import org.apache.commons.lang3.StringUtils;

import com.tb.pro.main.TestFileDBDetailPanel;
import com.tb.pro.main.TestFileDBFormPanel;
import com.tb.pro.main.common.enums.EnumsComponentsType;
import com.tb.pro.main.entity.ComponentsInfo;
import com.tb.pro.utils.IdGenUtils;
import com.tb.pro.utils.JButtonUtils;
import com.tb.pro.utils.LogUtils;

public class BaseFormPanel extends BasePanel{
	
	public BaseFormPanel(String instanceName, ComponentsInfo parent, ComponentsInfo box, Boolean followBox) {
		super(instanceName, parent, box, followBox);
	}

	@Override
	protected void init() {
		//默认的初始化
		super.init();
		this.jPanel.setLayout(new BorderLayout());
		//this.jPanel.setPreferredSize(new Dimension(width, height));
	}
	
	@Override
	protected void addCompont() {
		
		BaseFormPanel _this = this;
		
		BasePanel formPanel = getForm("formPanel", thisComponentsInfo, subBoxBasePanel);
		formPanel.jPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
		
		BasePanel buttonPanel = new BasePanel("saveButtonPanel",thisComponentsInfo,subBoxBasePanel,true) {
			
			@Override
			protected void init() {
				this.width = this.parent.getBasePanel().width;
				this.height = 50;
				super.init();
				this.jPanel.setMaximumSize(new Dimension(this.width, this.height));
				this.jPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
			}
			
			@Override
			protected void addCompont() {
				JButton saveButton = JButtonUtils.getButton("保存", Color.LIGHT_GRAY);
				this.addSubComponents(new ComponentsInfo("saveButton", "saveButton", EnumsComponentsType.ButtonNormal, saveButton),true);
			}

			@Override
			protected void buttonClick(String name, Object value) {
				_this.buttonClick(name,value);
			}
			
			
		};
		
		addSubComponents(formPanel.thisComponentsInfo, false);
		getPanel().add(formPanel.getPanel(),BorderLayout.CENTER);

		addSubComponents(buttonPanel.thisComponentsInfo, false);
		getPanel().add(buttonPanel.getPanel(),BorderLayout.SOUTH);
		
		getPanel().repaint();
		
		super.addCompont();
	}

	@Override
	protected void buttonClick(String name, Object value) {
		
		if (StringUtils.equals(name, "saveButton")) {
			
			if (parameters == null) {
				parameters = new HashMap<String,Object>();
			}
			
			refreshParameters();

			LogUtils.log(thisComponentsInfo," query parameters is : "+parameters, this.getClass());
			
			if (!parameters.containsKey("id")) {//新增
				
				parameters.put("id", IdGenUtils.uuid());

				Integer res = insertData(parameters);
				if (res != null) {
					if (res>0) {
						showMessage("添加数据成功");
						clearForm();
						if (boxBasePanel.getEnumsComponentsType().compareTo(EnumsComponentsType.BaseListPanel) == 0) {
							//关联了列表
							boxBasePanel.getBasePanel().reloadData(null);
						}
					}else{
						showMessage("添加数据失败");
					};
				}
			}else {//修改

				Integer res = updateData(parameters);
				if (res != null) {
					if (res>0) {
						showMessage("修改数据成功");
						if (boxBasePanel.getEnumsComponentsType().compareTo(EnumsComponentsType.BaseListPanel) == 0) {
							//关联了列表
							boxBasePanel.getBasePanel().reloadData(null);
						}
					}else{
						showMessage("修改数据失败");
					};
				}
				
			}
			this.submitButtonClick(name,value);
		}
	}
	
	/**
	 * 新增的业务逻辑实现
	 * @throws SQLException 
	 */
	protected Integer insertData(Map<String,Object> parameters) {return null;};
	/**
	 * 修改的业务逻辑实现
	 * @throws SQLException 
	 */
	protected Integer updateData(Map<String,Object> parameters) {return null;};
	/**
	 * 根据id获取数据的业务逻辑实现
	 * @throws SQLException 
	 */
	protected Map<String, Object> getData(String id){return null;};
	/**
	 * 提交按钮完成后的回调处理
	 * 比如关闭弹窗，刷新列表
	 */
	protected void submitButtonClick(String name,Object value) {}
	/**
	 * 
	 */
	protected BasePanel getForm(String string, ComponentsInfo parent, ComponentsInfo box) {return null;}
}
