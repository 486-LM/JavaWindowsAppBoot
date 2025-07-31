package com.tb.pro.models.testFileDB.view;

import java.util.Map;

import com.coolsn.modules.tb.tbToolsCommonUtils.model.result.TbToolsCommonResult;
import com.tb.pro.main.common.BaseFormPanel;
import com.tb.pro.main.common.BasePanel;
import com.tb.pro.main.entity.ComponentsInfo;
import com.tb.pro.models.testFileDB.dao.TestFileDao;
import com.tb.pro.utils.LogUtils;

/**
 * 
 * @author tb
 *
 */
public class TestFileDBFormPanel extends BaseFormPanel{
	
	private TestFileDao testFileDao;

	public TestFileDBFormPanel(String instanceName, ComponentsInfo parent, ComponentsInfo box, Boolean followBox,Map<String, Object> parameters) {
		super(instanceName, parent, box, followBox,parameters);
	}
	
	@Override
	protected void init() {
		testFileDao = new TestFileDao();
		super.init();
	}
	
	@Override
	protected BasePanel getForm(String name, ComponentsInfo parent, ComponentsInfo box) {
		BasePanel basePanel = new BasePanel(name,parent,box,true) {

			@Override
			protected void addCompont() {
				this.addTextFieldComponent("name", "名称");
				this.addTextFieldComponent("sort", "排序");
				this.addTextFieldComponent("sort2", "排序");
			}
			
		};
		return basePanel;
	}

	@Override
	protected Integer insertData(Map<String, Object> parameters){
		
		String name = (String) parameters.get("name");
		String sort = (String) parameters.get("sort");
		String id = (String) parameters.get("id");
		
		testFileDao.inset(id,name,sort);
		
		return 1;
	}

	@Override
	protected Integer updateData(Map<String, Object> parameters){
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
			LogUtils.error(this.thisComponentsInfo,"获取数据失败："+bean.getMessage(), this.getClass());
		}
		return bean.getData();
	}
	
}
