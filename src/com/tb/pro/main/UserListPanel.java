package com.tb.pro.main;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import javax.swing.JTable;

import com.tb.pro.dao.UserDao;
import com.tb.pro.main.common.BaseFormPanel;
import com.tb.pro.main.common.BaseListPanel;
import com.tb.pro.main.common.BasePanel;
import com.tb.pro.main.common.BaseQueryPanel;
import com.tb.pro.main.common.BaseTablePanel;
import com.tb.pro.utils.JTableUtils;

/**
 * 用户列表
 * @author tb
 *
 */
public class UserListPanel extends BaseListPanel{
	
	private UserDao userDao = new UserDao();
	
	public UserListPanel(Object parent) {
		super(parent);
		// TODO Auto-generated constructor stub
	}

	
	@Override
	protected BaseQueryPanel createQueryPanel(Object parent) {
		BaseQueryPanel baseQueryPanel = new BaseQueryPanel(this) {
			
			@Override
			protected void addCompont() {
				// TODO Auto-generated method stub
				//添加需要查询的字段
				addTextFieldComponent("name", "姓名");
				addTextFieldComponent("login_name", "登录名");
			}

			@Override
			protected BaseFormPanel addButtonClick(BaseFormPanel addFormPanel) {
				
				//弹出表单
				if (addFormPanel == null) {
					addFormPanel = new UserFormPanel(UserListPanel.this);
				}
				dialogOpen("新增用户", 510, 500, addFormPanel);
				
				return addFormPanel;
			}
		};
		return baseQueryPanel;
	}


	@Override
	protected BaseTablePanel createTablePanel(Object parent) {
		
		BaseTablePanel baseTablePanel = new BaseTablePanel(this) {

			@Override
			protected JTable getDataTable() {
				
				String name = (String) getListPanel().getParamenters("name");
				
				List<Map<String, Object>> datas = userDao.findUsers(name);
				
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
			protected BasePanel updateButtonClick(String id,BasePanel updateFormPanel) {
				
				if (updateFormPanel == null) {
					
					updateFormPanel = new UserFormPanel(UserListPanel.this);
					
				}
				updateFormPanel.setParamenters("id", id);
				boolean refreshData = ((UserFormPanel)updateFormPanel).refreshData();
				if (!refreshData) {//刷新失败
					showMessage("数据刷新失败");
					return null;
				}
				dialogOpen("修改用户", 510, 500, updateFormPanel);
				
				return updateFormPanel;
			}
		};

		return baseTablePanel;
	}

}
