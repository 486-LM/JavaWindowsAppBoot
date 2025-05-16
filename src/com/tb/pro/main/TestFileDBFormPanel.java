package com.tb.pro.main;

import java.sql.SQLException;
import java.util.Map;

import com.tb.pro.common.tbToolsCommonResult.TbToolsCommonResult;
import com.tb.pro.dao.OfficeDao;
import com.tb.pro.dao.TestFileDao;
import com.tb.pro.main.common.BaseFormPanel;
import com.tb.pro.utils.LogUtils;

/**
 * 
 * @author tb
 *
 */
public class TestFileDBFormPanel extends BaseFormPanel{
	
	private TestFileDao testFileDao = new TestFileDao();

	public TestFileDBFormPanel(Object parent) {
		super(parent);
		// TODO Auto-generated constructor stub
	}
	
	@Override
	protected void addCompont() {
		
		addTextFieldComponent("name", "名称");
		addTextFieldComponent("sort", "排序");
		
	}

	@Override
	protected int insertData(Map<String, Object> parameters){
		
		String name = (String) parameters.get("name");
		String sort = (String) parameters.get("sort");
		String id = (String) parameters.get("id");
		
		testFileDao.inset(id,name,sort);
		
		return 1;
	}

	@Override
	protected int updateData(Map<String, Object> parameters){
		// TODO Auto-generated method stub
		String name = (String) parameters.get("name");
		String sort = (String) parameters.get("sort");
		String id = (String) parameters.get("id");

		return testFileDao.update(id, name, sort);
		
	}
	
	@Override
	protected Map<String, Object> getData(String id){
		
		TbToolsCommonResult<Map<String, Object>> bean = testFileDao.get(id);
		if (!bean.isSuccess()) {
			LogUtils.error("获取数据失败："+bean.getMessage(), this.getClass());
		}
		return bean.getData();
	}

	
}
