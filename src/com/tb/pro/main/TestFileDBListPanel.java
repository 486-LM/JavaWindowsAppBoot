package com.tb.pro.main;

import java.util.List;
import java.util.Map;

import javax.swing.JTable;

import com.coolsn.modules.tb.tbToolsCommonUtils.model.result.TbToolsCommonResult;
import com.tb.pro.dao.TestFileDao;
import com.tb.pro.main.common.BaseFormPanel;
import com.tb.pro.main.common.BaseListPanel;
import com.tb.pro.main.common.BasePanel;
import com.tb.pro.main.common.BaseQueryPanel;
import com.tb.pro.main.common.BaseTablePanel;
import com.tb.pro.utils.JTableUtils;
import com.tb.pro.utils.LogUtils;

/**
 * 机构列表
 * @author tb
 *
 */
public class TestFileDBListPanel extends BaseListPanel{
	
	private TestFileDao testFileDao = new TestFileDao();
	
	public TestFileDBListPanel(Object parent) {
		super(parent);
	}

	@Override
	protected BaseQueryPanel createQueryPanel(Object parent) {
		return new BaseQueryPanel(this) {
			
			@Override
			protected void addCompont() {
				addTextFieldComponent("name", "名称");
			}

			@Override
			protected BaseFormPanel addButtonClick(BaseFormPanel addFormPanel) {
				
				if (addFormPanel == null) {
					addFormPanel = new TestFileDBFormPanel(TestFileDBListPanel.this);
				}
				dialogOpen("新增数据", 510, 500, addFormPanel);
				
				return addFormPanel;
			}
		};
	}

	@Override
	protected BaseTablePanel createTablePanel(Object parent) {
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
					
					updateFormPanel = new TestFileDBFormPanel(TestFileDBListPanel.this);
					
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
					
					detailPanel = new TestFileDBDetailPanel(TestFileDBListPanel.this);
					
				}
				detailPanel.setParamenters("id", id);
				boolean refreshData = ((TestFileDBDetailPanel)detailPanel).refreshData();
				if (!refreshData) {//刷新失败
					showMessage("详情查看失败");
					return null;
				}
				dialogOpen("修改机构", 510, 500, detailPanel,false,false);
				
				return detailPanel;
			}
		};
	}
	
}
