package com.tb.pro.main;

import java.util.List;
import java.util.Map;

import javax.swing.JTable;

import com.tb.pro.main.common.BaseListPanel;
import com.tb.pro.main.common.BaseQueryPanel;
import com.tb.pro.main.common.BaseTablePanel;
import com.tb.pro.main.dao.OfficeDao;
import com.tb.pro.main.entity.ComponentsInfo;
import com.tb.pro.utils.JTableUtils;

/**
 * 机构列表
 * @author tb
 *
 */
public class OfficeListPanel extends BaseListPanel{
	
	private OfficeDao officeDao;

	public OfficeListPanel(String instanceName, ComponentsInfo parent, ComponentsInfo box, boolean followBox) {
		super(instanceName, parent, box, followBox);
		// TODO Auto-generated constructor stub
	}

	@Override
	protected void init() {
		officeDao = new OfficeDao();
		super.init();
	}

	@Override
	protected BaseQueryPanel createQueryPanel(String instanceName, ComponentsInfo parent, ComponentsInfo box) {
		//query panel
		return new BaseQueryPanel(instanceName,parent,box,true) {
					
					@Override
					protected void addCompont() {
						// TODO Auto-generated method stub
						addTextFieldComponent("name", "机构名");
					}

					/*
					@Override
					protected BaseFormPanel addButtonClick(BaseFormPanel addFormPanel) {
						
						if (addFormPanel == null) {
							addFormPanel = new OfficeFormPanel(OfficeListPanel.this);
						}
						dialogOpen("新增机构", 510, 500, addFormPanel);
						
						return addFormPanel;
					}
					*/
				};
	}

	@Override
	protected BaseTablePanel createTablePanel(String instanceName, ComponentsInfo parent, ComponentsInfo box) {
		return new BaseTablePanel(instanceName,parent,box,true) {

			@Override
			protected JTable getDataTable(Map<String, Object> parameters) {
				
				String name = getParamenters("name", parameters);
				
				List<Map<String, Object>> datas = officeDao.findList(name);
				
				JTable table = JTableUtils.getTable(new Object[] {"id","机构名","排序"}, new String[] {"id","name","sort"},0, datas, width, height);
				
				return table;
				
			}



			@Override
			protected boolean deleteData(String id) {
		        showMessage("删除id："+id);
				return false;
			}
			
			/*
			@Override
			protected ComponentsInfo updateButtonClick(String id,ComponentsInfo updateFormPanel) {
				
				if (updateFormPanel == null) {
					
					updateFormPanel = new OfficeFormPanel("officeUpdateFormPanel");
					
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
			*/
		};
	}
	
	
}
