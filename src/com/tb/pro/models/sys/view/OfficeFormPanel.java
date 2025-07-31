package com.tb.pro.models.sys.view;

import java.sql.SQLException;
import java.util.Map;

import com.tb.pro.main.common.BaseFormPanel;
import com.tb.pro.main.common.BasePanel;
import com.tb.pro.main.entity.ComponentsInfo;
import com.tb.pro.models.sys.dao.OfficeDao;

/**
 * 机构表单
 * @author tb
 *
 */
public class OfficeFormPanel extends BaseFormPanel{
	
	private OfficeDao officeDao;

	public OfficeFormPanel(String instanceName, ComponentsInfo parent, ComponentsInfo box, Boolean followBox,Map<String, Object> parameters) {
		super(instanceName, parent, box, followBox,parameters);
	}

	@Override
	protected void init() {
		officeDao = new OfficeDao();
		super.init();
	}
	
	@Override
	protected BasePanel getForm(String name, ComponentsInfo parent, ComponentsInfo box) {
		BasePanel basePanel = new BasePanel(name,parent,box,true) {

			@Override
			protected void addCompont() {
				this.addTextFieldComponent("name", "机构名");
				this.addTextFieldComponent("sort", "排序");
			}
			
		};
		return basePanel;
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
