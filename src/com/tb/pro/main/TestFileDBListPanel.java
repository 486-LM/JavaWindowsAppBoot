package com.tb.pro.main;

import java.awt.BorderLayout;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import javax.swing.JPanel;
import javax.swing.JTable;

import com.tb.pro.common.BasePanel;
import com.tb.pro.common.BaseQueryPanel;
import com.tb.pro.common.BaseTablePanel;
import com.tb.pro.common.tbToolsCommonResult.TbToolsCommonResult;
import com.tb.pro.dao.TestFileDao;
import com.tb.pro.utils.JTableUtils;

/**
 * 机构列表
 * @author tb
 *
 */
public class TestFileDBListPanel extends BasePanel{
	
	private TestFileDao testFileDao = new TestFileDao();

	//面板名称
	public final static String pannelNameFinal = TestFileDBListPanel.class.getName();
	
	public TestFileDBListPanel(Object parent) {
		super(parent);
	}

	@Override
	protected void init() {
		
		jPanel.setLayout(new BorderLayout());
		
	}

	@Override
	protected void addCompont() {
		
		//query panel
		BaseQueryPanel queryPanel = new BaseQueryPanel(this) {
			
			@Override
			protected void addCompont() {
				// TODO Auto-generated method stub
				addTextFieldComponent("name", "测试文件数据库");
			}

			@Override
			protected BasePanel addButtonClick(BasePanel addFormPanel) {
				
				if (addFormPanel == null) {
					addFormPanel = new OfficeFormPanel(TestFileDBListPanel.this);
				}
				dialogOpen("新增机构", 510, 500, addFormPanel);
				
				return addFormPanel;
			}
		};
		BaseTablePanel tablePanel = new BaseTablePanel(this) {

			@Override
			protected JTable getDataTable() {
				
				String name = (String) getParamenters("name");
				
				TbToolsCommonResult<List<Map<String, Object>>> datasResult = testFileDao.findList(name);
				if (!datasResult.isSuccess()) {
					showMessage(datasResult.getMessage());
					return null;
				}
				JTable table = JTableUtils.getTable(new Object[] {"id","名称"}, new String[] {"id","name"},0, datasResult.getData(), width, height);
				
				return table;
				
			}



			@Override
			protected boolean deleteData(String id) {
		        showMessage("删除id："+id);
				return false;
			}
			
			@Override
			protected BasePanel updateButtonClick(String id,BasePanel updateFormPanel) throws SQLException {
				
				if (updateFormPanel == null) {
					
					updateFormPanel = new OfficeFormPanel(TestFileDBListPanel.this);
					
				}
				updateFormPanel.setParamenters("id", id);
				boolean refreshData = ((OfficeFormPanel)updateFormPanel).refreshData();
				if (!refreshData) {//刷新失败
					showMessage("数据刷新失败");
					return null;
				}
				dialogOpen("修改机构", 510, 500, updateFormPanel);
				
				return updateFormPanel;
			}
		};
		
		jPanel.add(queryPanel.getPanel(),BorderLayout.NORTH);
		jPanel.add(tablePanel.getPanel(),BorderLayout.CENTER);
		
		setComponent("queryPanel", queryPanel);
		setComponent("tablePanel", tablePanel);
	}

	@Override
	public JPanel reloadData() {
		
		BaseTablePanel tablePanel = (BaseTablePanel) getComponent("tablePanel");
		tablePanel.reloadData(parameters);
		
		return jPanel;
	}

	@Override
	protected String getName() {
		return pannelNameFinal;
	}
	
	
}
