package com.tb.pro.models.sys.view;

import java.sql.SQLException;
import java.util.Map;

import com.tb.pro.common.Constant;
import com.tb.pro.main.common.BaseFormPanel;
import com.tb.pro.main.common.BasePanel;
import com.tb.pro.main.entity.ComponentsInfo;
import com.tb.pro.models.sys.dao.UserDao;

/**
 * 用户表单
 * @author tb
 *
 */
public class UserFormPanel extends BaseFormPanel{

	private UserDao userDao;

	public UserFormPanel(String instanceName, ComponentsInfo parent, ComponentsInfo box, Boolean followBox,Map<String, Object> parameters) {
		super(instanceName, parent, box, followBox,parameters);
	}

	@Override
	protected void init() {
		userDao = new UserDao();
		super.init();
	}
	

	@Override
	protected BasePanel getForm(String name, ComponentsInfo parent, ComponentsInfo box) {
		BasePanel basePanel = new BasePanel(name,parent,box,true) {

			@Override
			protected void addCompont() {
				addTextFieldComponent("name", "姓名");
				addTextFieldComponent("login_name", "登录名");
			}
			
		};
		return basePanel;
	}

	@Override
	protected Integer insertData(Map<String, Object> parameters){
		
		String name = (String) parameters.get("name");
		String loginName = (String) parameters.get("login_name");
		String loginPwd = (String) parameters.get(Constant.LOGIN_PWD_CLOUMNNAME);
		String id = (String) parameters.get("id");
		
		try {
			return userDao.insertUsers(id, name, loginName,loginPwd);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return 0;
	}

	@Override
	protected Integer updateData(Map<String, Object> parameters){
		// TODO Auto-generated method stub
		String name = (String) parameters.get("name");
		String loginName = (String) parameters.get("login_name");
		String loginPwd = (String) parameters.get(Constant.LOGIN_PWD_CLOUMNNAME);
		String id = (String) parameters.get("id");
		try {
			return userDao.updateUser(id, name, loginName,loginPwd);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return 0;
	}
	
	@Override
	protected Map<String, Object> getData(String id){
		
		Map<String, Object> bean = null;
		try {
			bean = userDao.getUser(id);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return bean;
	}

	
}
