package com.tb.pro.main;

import java.awt.Dimension;
import java.util.List;
import java.util.Map;

import javax.swing.JTable;

import com.coolsn.modules.tb.tbToolsCommonUtils.model.result.TbToolsCommonResult;
import com.tb.pro.dao.TestFileDao;
import com.tb.pro.main.common.BaseDetailPanel;
import com.tb.pro.utils.JTableUtils;
import com.tb.pro.utils.LogUtils;

/**
 * 
 * @author tb
 *
 */
public class TestFileDBDetailPanel extends BaseDetailPanel{
	
	private TestFileDao testFileDao = new TestFileDao();

	public TestFileDBDetailPanel(Object parent) {
		super(parent);
	}
	
	@Override 
	protected void addCompont() {
		
		addTextFieldComponent("name", "名称");
		addTextFieldComponent("sort", "排序");
		addTextFieldComponent("id", "id");
		
		LogUtils.log("name="+getValue("name"), this.getClass());
		
		TbToolsCommonResult<List<Map<String, Object>>> bean = testFileDao.findList(null);
		if (!bean.isSuccess()) {
			LogUtils.error("获取数据失败："+bean.getMessage(), this.getClass());
		}
		List<Map<String, Object>> dataList = bean.getData();
		dataList.addAll(dataList);
		JTable jTable = JTableUtils.getTable(new Object[] {"id","名称","排序","名称","排序","名称","排序","名称","排序","名称","排序"}, new String[] {"id","name","sort","name","sort","name","sort","name","sort","name","sort"}
		, 0, dataList);
		jTable.setSize(new Dimension(0, 200));
		
		addTableComponent("detailTable", jTable);
		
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
