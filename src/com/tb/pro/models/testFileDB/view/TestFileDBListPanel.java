package com.tb.pro.models.testFileDB.view;

import java.awt.BorderLayout;
import java.util.List;
import java.util.Map;

import javax.swing.JTable;

import com.coolsn.modules.tb.tbToolsCommonUtils.model.result.TbToolsCommonResult;
import com.google.common.collect.Maps;
import com.tb.pro.main.common.BaseListPanel;
import com.tb.pro.main.common.BasePanel;
import com.tb.pro.main.common.BaseQueryPanel;
import com.tb.pro.main.common.BaseTablePanel;
import com.tb.pro.main.common.enums.EnumsComponentsType;
import com.tb.pro.main.entity.ComponentsInfo;
import com.tb.pro.models.testFileDB.dao.TestFileDao;
import com.tb.pro.utils.JTableUtils;
import com.tb.pro.utils.LogUtils;

/**
 * 机构列表
 * @author tb
 *
 */
public class TestFileDBListPanel extends BaseListPanel{

	private TestFileDao testFileDao;
	BaseListPanel _this = this;

	public TestFileDBListPanel(String instanceName, ComponentsInfo parent, ComponentsInfo box, Boolean followBox) {
		super(instanceName, parent, box, followBox);
	}
	
	@Override
	protected void init() {
		testFileDao = new TestFileDao();
		super.init();
	}

	@Override
	protected BaseQueryPanel createQueryPanel(String name,ComponentsInfo parent,ComponentsInfo box) {
		
		BaseQueryPanel baseQueryPanel = new BaseQueryPanel(name,parent,box,false) {
			
			@Override
			protected void addCompont() {
				//添加需要查询的字段
				this.addTextFieldComponent("name", "名称");
				this.addTextFieldComponent("name2", "名称");
				
				super.addCompont();
			}

			@Override
			protected void addButtonClick(String name, Object value) {
				
				ComponentsInfo componentsInfo = BasePanel.getComponentCreateIfNotExsit("TestFileDBFormPanel", TestFileDBFormPanel.class, EnumsComponentsType.BaseFormPanel,_this.thisComponentsInfo, _this.subBoxBasePanel);
				
				if (componentsInfo != null) {
					componentsInfo.getBasePanel().clearForm();
					dialogOpen("添加", 510, 500, componentsInfo);
					
				}
			}

			@Override
			protected void queryButtonClick(String name, Object value) {
				_this.reloadTableData(this.parameters);
			}
			
		};
		return baseQueryPanel;
	}
	
	@Override
	protected BaseTablePanel createTablePanel(String name,ComponentsInfo parent,ComponentsInfo box) {
		return new BaseTablePanel(name,parent,box,false) {
			
			@Override
			protected void init() {
				super.init();
				this.jPanel.setLayout(new BorderLayout());
			}

			@Override
			protected JTable getDataTable(Map<String, Object> parameters) {
				
				String name = getParamenters("name", parameters);
				
				TbToolsCommonResult<List<Map<String, Object>>> datasResult = testFileDao.findList(name);
				if (!datasResult.isSuccess()) {
					LogUtils.error(this.thisComponentsInfo,"获取文件数据库测试数据列表失败："+datasResult.getMessage(), this.getClass(),datasResult.getE());
					return null;
				}
				JTable table = JTableUtils.getTable(new Object[] {"id","名称","排序"}, new String[] {"id","name","sort"},0, datasResult.getData());
				//table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
				return table;
				
			}



			@Override
			protected boolean deleteData(String id) {
		        LogUtils.log(this.thisComponentsInfo,"删除id："+id,this.getClass());
		        testFileDao.delete(id);
				return true;
			}
			
			@Override
			protected ComponentsInfo updateButtonClick(String id) {

				Map<String, Object> parameters = Maps.newHashMap();
				parameters.put("id", id);
				ComponentsInfo componentsInfo = BasePanel.getComponentCreateIfNotExsit("TestFileDBFormPanel", TestFileDBFormPanel.class, EnumsComponentsType.BaseFormPanel,_this.thisComponentsInfo, _this.subBoxBasePanel,parameters);
				
				if (componentsInfo != null) {
					dialogOpen("修改", 510, 500, componentsInfo);
					
					return componentsInfo;
				}else {
					return null;
				}
			}

			@Override
			protected ComponentsInfo detailButtonClick(String id) {
				
				Map<String, Object> parameters = Maps.newHashMap();
				parameters.put("id", id);
				ComponentsInfo componentsInfo = BasePanel.getComponentCreateIfNotExsit("TestFileDBDetailPanel", TestFileDBDetailPanel.class, EnumsComponentsType.BaseDetailPanel,_this.thisComponentsInfo, _this.subBoxBasePanel,parameters);
				
				if (componentsInfo != null) {
					dialogOpen("详情", 510, 500, componentsInfo);
					return componentsInfo;
				}else {
					return null;
				}
			}
		};
	}
	
}
