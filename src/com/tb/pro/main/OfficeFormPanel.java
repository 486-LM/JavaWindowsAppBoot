package com.tb.pro.main;

import java.sql.SQLException;
import java.util.Map;

import com.tb.pro.dao.OfficeDao;
import com.tb.pro.main.common.BaseFormPanel;

/**
 * 机构表单
 * @author tb
 *
 */
public class OfficeFormPanel extends BaseFormPanel{
	
	private OfficeDao officeDao = new OfficeDao();

	public OfficeFormPanel(Object parent) {
		super(parent);
		// TODO Auto-generated constructor stub
	}
	
	@Override
	protected void addCompont() {
		
		addTextFieldComponent("name", "机构名");
		addTextFieldComponent("sort", "排序");
		
	}

	@Override
	protected int insertData(Map<String, Object> parameters){
		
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
	protected int updateData(Map<String, Object> parameters){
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
