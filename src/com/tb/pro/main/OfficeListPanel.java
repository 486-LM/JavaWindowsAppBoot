package com.tb.pro.main;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import javax.swing.JTable;

import com.tb.pro.dao.OfficeDao;
import com.tb.pro.main.common.BaseFormPanel;
import com.tb.pro.main.common.BaseListPanel;
import com.tb.pro.main.common.BasePanel;
import com.tb.pro.main.common.BaseQueryPanel;
import com.tb.pro.main.common.BaseTablePanel;
import com.tb.pro.utils.JTableUtils;

/**
 * 机构列表
 * @author tb
 *
 */
public class OfficeListPanel extends BaseListPanel{
	
	private OfficeDao officeDao = new OfficeDao();
	
	public OfficeListPanel(Object parent) {
		super(parent);
	}

	@Override
	protected BaseQueryPanel createQueryPanel(Object parent) {
		//query panel
		return new BaseQueryPanel(this) {
					
					@Override
					protected void addCompont() {
						// TODO Auto-generated method stub
						addTextFieldComponent("name", "机构名");
					}

					@Override
					protected BaseFormPanel addButtonClick(BaseFormPanel addFormPanel) {
						
						if (addFormPanel == null) {
							addFormPanel = new OfficeFormPanel(OfficeListPanel.this);
						}
						dialogOpen("新增机构", 510, 500, addFormPanel);
						
						return addFormPanel;
					}
				};
	}

	@Override
	protected BaseTablePanel createTablePanel(Object parent) {
		return new BaseTablePanel(this) {

			@Override
			protected JTable getDataTable() {
				
				String name = (String) getParamenters("name");
				
				List<Map<String, Object>> datas = officeDao.findList(name);
				
				JTable table = JTableUtils.getTable(new Object[] {"id","机构名","排序"}, new String[] {"id","name","sort"},0, datas, width, height);
				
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
					
					updateFormPanel = new OfficeFormPanel(OfficeListPanel.this);
					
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
	}
	
	
}
