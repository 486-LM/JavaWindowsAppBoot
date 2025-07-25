package com.tb.pro.main;

import java.sql.SQLException;
import java.util.Map;

import com.tb.pro.main.common.BaseFormPanel;
import com.tb.pro.main.dao.OfficeDao;
import com.tb.pro.main.entity.ComponentsInfo;

/**
 * 机构表单
 * @author tb
 *
 */
public class OfficeFormPanel extends BaseFormPanel{
	
	private OfficeDao officeDao;

	public OfficeFormPanel(String instanceName, ComponentsInfo parent, ComponentsInfo box, boolean followBox) {
		super(instanceName, parent, box, followBox);
	}

	@Override
	protected void init() {
		officeDao = new OfficeDao();
		super.init();
	}
	
	@Override
	protected void addCompont() {
		
		addTextFieldComponent("name", "机构名");
		addTextFieldComponent("sort", "排序");
		
	}

	@Override
	protected Integer insertData(Map<String, Object> parameters){
		
		String name = (String) parameters.get("name");
		String sort = (String) parameters.get("sort");
		String id = (String) parameters.get("id");
		
		try {
			return officeDao.insertOffice(id, name, sort);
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
		String sort = (String) parameters.get("sort");
		String id = (String) parameters.get("id");
		try {
			return officeDao.updateOffice(id, name, sort);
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
			bean = officeDao.getOffice(id);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return bean;
	}

	
}
