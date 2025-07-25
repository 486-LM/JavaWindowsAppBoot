package com.tb.pro.main;

import java.awt.Dimension;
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
public class TestFileDBDetailPanel extends BaseDetailPanel{
	
	private TestFileDao testFileDao;

	public TestFileDBDetailPanel(String instanceName, ComponentsInfo parent, ComponentsInfo box, boolean followBox) {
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
		
		//LogUtils.log("name="+getValue("name"), this.getClass());
		
		
		/**
		 * 模式1
		 */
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
		
		addFileButtonFieldComponent("fileButton", "文件");
		
		addNormalButtonFieldComponent("normalButton", "按钮");
		
		/**
		 * 模式二
		 */
		//addTableComponent(getTablePannel());
		
	}

	@Override
	protected Map<String, Object> getData(String id){
		
		TbToolsCommonResult<Map<String, Object>> bean = testFileDao.get(id);
		if (!bean.isSuccess()) {
			LogUtils.error("获取数据失败："+bean.getMessage(), this.getClass());
		}
		return bean.getData();
	}
	
	
	
	@Override
	protected void buttonClick(String name, Object value) {
		LogUtils.log("buttonClick-->name："+name+"，value："+value, this.getClass());
	}

	/*
	private BaseTablePanel getTablePannel() {
		
		return new BaseTablePanel(this) {

			@Override
			protected JTable getDataTable() {
				
				String name = (String) getListPanel().getParamenters("name");
				
				TbToolsCommonResult<List<Map<String, Object>>> datasResult = testFileDao.findList(name);
				if (!datasResult.isSuccess()) {
					LogUtils.error("获取文件数据库测试数据列表失败："+datasResult.getMessage(), this.getClass(),datasResult.getE());
					return null;
				}
				JTable table = JTableUtils.getTable(new Object[] {"id","名称","排序"}, new String[] {"id","name","sort"},0, datasResult.getData());
				
				return table;
				
			}



			@Override
			protected boolean deleteData(String id) {
		        showMessage("删除id："+id);
		        testFileDao.delete(id);
				return true;
			}
			
			@Override
			protected BasePanel updateButtonClick(String id,BasePanel updateFormPanel) {
				
				if (updateFormPanel == null) {
					
					updateFormPanel = new TestFileDBFormPanel(TestFileDBDetailPanel.this);
					
				}
				updateFormPanel.setParamenters("id", id);
				boolean refreshData = ((TestFileDBFormPanel)updateFormPanel).refreshData();
				if (!refreshData) {//刷新失败
					showMessage("数据刷新失败");
					return null;
				}
				dialogOpen("修改机构", 510, 500, updateFormPanel);
				
				return updateFormPanel;
			}

			@Override
			protected BasePanel detailButtonClick(String id, BasePanel detailPanel) {
				
				if (detailPanel == null) {
					
					detailPanel = new TestFileDBDetailPanel(TestFileDBDetailPanel.this);
					
				}
				detailPanel.setParamenters("id", id);
				boolean refreshData = ((TestFileDBDetailPanel)detailPanel).refreshData();
				if (!refreshData) {//刷新失败
					showMessage("详情查看失败");
					return null;
				}
				dialogOpen("修改机构", 510, 500, detailPanel);
				
				return detailPanel;
			}
		};
	}

		*/
}
