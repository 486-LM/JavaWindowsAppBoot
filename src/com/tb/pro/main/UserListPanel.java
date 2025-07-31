package com.tb.pro.main;

import java.awt.BorderLayout;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import javax.swing.JTable;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.tb.pro.main.common.BaseListPanel;
import com.tb.pro.main.common.BasePanel;
import com.tb.pro.main.common.BaseQueryPanel;
import com.tb.pro.main.common.BaseTablePanel;
import com.tb.pro.main.common.enums.EnumsComponentsType;
import com.tb.pro.main.dao.UserDao;
import com.tb.pro.main.entity.ComponentsInfo;
import com.tb.pro.utils.JTableUtils;
import com.tb.pro.utils.LogUtils;

/**
 * 用户列表
 * @author tb
 *
 */
public class UserListPanel extends BaseListPanel{
	
	private UserDao userDao;
	BaseListPanel _this = this;

	public UserListPanel(String instanceName, ComponentsInfo parent, ComponentsInfo box, Boolean followBox) {
		super(instanceName, parent, box, followBox);
	}

	@Override
	protected void init() {
		userDao = new UserDao();
		super.init();
	}
	
	@Override
	protected BaseQueryPanel createQueryPanel(String instanceName,ComponentsInfo parent,ComponentsInfo box) {
		
		BaseQueryPanel baseQueryPanel = new BaseQueryPanel(instanceName,parent,box,false) {
			
			@Override
			protected void addCompont() {
				//添加需要查询的字段
				addTextFieldComponent("name", "姓名");
				addTextFieldComponent("login_name", "登录名");
				
				super.addCompont();
			}

			@Override
			protected void addButtonClick(String name, Object value) {
				
				ComponentsInfo componentsInfo = BasePanel.getComponentCreateIfNotExsit("UserFormPanel", UserFormPanel.class, EnumsComponentsType.BaseFormPanel,_this.thisComponentsInfo, _this.subBoxBasePanel);
				
				if (componentsInfo != null) {
					componentsInfo.getBasePanel().clearForm();
					dialogOpen("添加", 510, 500, componentsInfo);
					
				}
			}

			@Override
			protected void queryButtonClick(String name, Object value) {
				_this.reloadData(this.parameters);
			}
			
		};
		return baseQueryPanel;
	}

	
	@Override
	protected BaseTablePanel createTablePanel(String instanceName,ComponentsInfo parent,ComponentsInfo box) {
		
		return new BaseTablePanel(instanceName,parent,box,false) {
			
			@Override
			protected void init() {
				super.init();
				this.jPanel.setLayout(new BorderLayout());
			}

			@Override
			protected JTable getDataTable(Map<String, Object> parameters) {
				
				String name = getParamenters("name", parameters);
				
				List<Map<String, Object>> datas = userDao.findUsers(name);
				if (datas == null) {
					LogUtils.error(this.thisComponentsInfo,"获取用户数据列表失败：", this.getClass());
					return null;
				}
				JTable table = JTableUtils.getTable(new Object[] {"id","姓名","登录名"}, new String[] {"id","name","login_name"},0, datas);
				
				return table;
				
			}



			@Override
			protected boolean deleteData(String id) {
		        LogUtils.log(this.thisComponentsInfo,"删除id："+id,this.getClass());
		        userDao.deleteUser(id);
				return true;
			}
			
			@Override
			protected ComponentsInfo updateButtonClick(String id) {
				
				ComponentsInfo componentsInfo = BasePanel.getComponentCreateIfNotExsit("UserFormPanel", UserFormPanel.class, EnumsComponentsType.BaseFormPanel,_this.thisComponentsInfo, _this.subBoxBasePanel);
				
				if (componentsInfo != null) {
					componentsInfo.getBasePanel().refreshData(id);
					dialogOpen("修改", 510, 500, componentsInfo);
					
					return componentsInfo;
				}else {
					return null;
				}
			}

			@Override
			protected ComponentsInfo detailButtonClick(String id) {
				showMessage("懒得做，自己看TestFileDBListPanel.java的处理逻辑");
				return null;
			}
		};
	}

}
