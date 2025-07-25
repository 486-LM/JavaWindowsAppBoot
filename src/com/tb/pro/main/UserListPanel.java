package com.tb.pro.main;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import javax.swing.JTable;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.tb.pro.main.common.BaseListPanel;
import com.tb.pro.main.common.BaseQueryPanel;
import com.tb.pro.main.common.BaseTablePanel;
import com.tb.pro.main.dao.UserDao;
import com.tb.pro.main.entity.ComponentsInfo;
import com.tb.pro.utils.JTableUtils;

/**
 * 用户列表
 * @author tb
 *
 */
public class UserListPanel extends BaseListPanel{
	
	private UserDao userDao;

	public UserListPanel(String instanceName, ComponentsInfo parent, ComponentsInfo box, boolean followBox) {
		super(instanceName, parent, box, followBox);
	}

	@Override
	protected void init() {
		userDao = new UserDao();
		super.init();
	}
	
	@Override
	protected BaseQueryPanel createQueryPanel(String name,ComponentsInfo parent,ComponentsInfo box) {
		
		BaseQueryPanel baseQueryPanel = new BaseQueryPanel(name,parent,box,true) {
			
			@Override
			protected void addCompont() {
				//添加需要查询的字段
				addTextFieldComponent("name", "姓名");
				addTextFieldComponent("login_name", "登录名");
				
				super.addCompont();
			}
			
		};
		return baseQueryPanel;
	}

	
	@Override
	protected BaseTablePanel createTablePanel(String name,ComponentsInfo parent,ComponentsInfo box) {
		
		BaseTablePanel baseTablePanel = new BaseTablePanel(name,parent,box,true) {

			@Override
			protected JTable getDataTable(Map<String, Object> parameters) {
				
				String name = getParamenters("name", parameters);
				
				List<Map<String, Object>> datas = userDao.findUsers(name);
				
				datas = Lists.newArrayList();
				Map<String, Object> row = Maps.newHashMap();
				row.put("id", "1");
				row.put("login_name", "2");
				row.put("name", "3");
				datas.add(row);
				JTable table = JTableUtils.getTable(new Object[] {"id","登录名","姓名"}, new String[] {"id","login_name","name"},0, datas, width, height);
				
				return table;
				
			}



			@Override
			protected boolean deleteData(String id) {
		        
				int res;
				try {
					res = userDao.deleteUser(id);
					if (res > 0) {
						return true;
					}
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				return false;
			}
			
			@Override
			protected ComponentsInfo updateButtonClick(String id) {
				
				return null;
			}
		};

		return baseTablePanel;
	}

}
