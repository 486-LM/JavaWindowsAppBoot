package com.tb.pro.main;

import java.util.List;
import java.util.Map;

import javax.swing.JTable;

import com.coolsn.modules.tb.tbToolsCommonUtils.model.result.TbToolsCommonResult;
import com.tb.pro.main.common.BaseDetailPanel;
import com.tb.pro.main.dao.TestFileDao;
import com.tb.pro.main.entity.ComponentsInfo;
import com.tb.pro.utils.JTableUtils;
import com.tb.pro.utils.LogUtils;

/**
 * 
 * @author tb
 *
 */
public class TestFileDBDetailPanel2 extends BaseDetailPanel{

	private TestFileDao testFileDao;

	public TestFileDBDetailPanel2(String instanceName, ComponentsInfo parent, ComponentsInfo box, Boolean followBox) {
		super(instanceName, parent, box, followBox);
	}
	
	@Override
	protected void init() {
		testFileDao = new TestFileDao();
		super.init();
	}
	
	@Override
	protected void addCompont() {
		
		addTextFieldComponent("name", "名称");
		addTextFieldComponent("sort", "排序");
		addTextFieldComponent("id", "id");
		
		TbToolsCommonResult<List<Map<String, Object>>> bean = testFileDao.findList(null);
		if (!bean.isSuccess()) {
			LogUtils.error(this.thisComponentsInfo,"获取数据失败："+bean.getMessage(), this.getClass());
		}
		JTable jTable = JTableUtils.getTable(new Object[] {"id","名称","排序"}, new String[] {"id","name","sort"}, 0, bean.getData(), 800, 150);
		addTableComponent("table", jTable);
		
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
