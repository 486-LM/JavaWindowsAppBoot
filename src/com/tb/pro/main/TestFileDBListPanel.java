package com.tb.pro.main;

import java.util.List;
import java.util.Map;

import javax.swing.JPanel;
import javax.swing.JTable;

import com.coolsn.modules.tb.tbToolsCommonUtils.model.result.TbToolsCommonResult;
import com.tb.pro.main.common.BaseListPanel;
import com.tb.pro.main.common.BaseQueryPanel;
import com.tb.pro.main.common.BaseTablePanel;
import com.tb.pro.main.common.enums.EnumsComponentsType;
import com.tb.pro.main.dao.TestFileDao;
import com.tb.pro.main.entity.ComponentsInfo;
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

	public TestFileDBListPanel(String instanceName, ComponentsInfo parent, ComponentsInfo box, boolean followBox) {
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
				
				super.addCompont();
			}

			@Override
			protected void addButtonClick(String name, Object value) {
				TestFileDBFormPanel testFileDBFormPanel = new TestFileDBFormPanel("TestFileDBFormPanel",_this.thisComponentsInfo,_this.subBoxBasePanel,false);
				dialogOpen("添加", 500, 500, testFileDBFormPanel.thisComponentsInfo);
			}

			@Override
			protected void queryButtonClick(String name, Object value) {
				_this.reloadData(this.parameters);
			}
			
		};
		return baseQueryPanel;
	}
	
	@Override
	protected BaseTablePanel createTablePanel(String name,ComponentsInfo parent,ComponentsInfo box) {
		return new BaseTablePanel(name,parent,box,false) {

			@Override
			protected JTable getDataTable(Map<String, Object> parameters) {
				
				String name = getParamenters("name", parameters);
				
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
			protected ComponentsInfo updateButtonClick(String id) {
				
				/*
				updateFormPanel.getBasePanel().setParamenters("id", id);
				
				boolean refreshData = ((TestFileDBFormPanel)updateFormPanel.getBasePanel()).refreshData();
				if (!refreshData) {//刷新失败
					showMessage("数据刷新失败");
					return null;
				}
				dialogOpen("修改机构", 510, 500, updateFormPanel);
				
				return updateFormPanel;
				*/
				return null;
			}

			@Override
			protected ComponentsInfo detailButtonClick(String id) {
				
				TestFileDBDetailPanel testFileDBDetailPanel;
				
				ComponentsInfo testFileDBDetailPanelComponentsInfo = getComponent("TestFileDBDetailPanel", EnumsComponentsType.BaseDetailPanel, _this.subBoxBasePanel);
				if (testFileDBDetailPanelComponentsInfo == null) {
					//还没有构建，进行构建
					testFileDBDetailPanel = new TestFileDBDetailPanel("TestFileDBDetailPanel", _this.thisComponentsInfo, _this.subBoxBasePanel, false);
					testFileDBDetailPanelComponentsInfo = new ComponentsInfo("TestFileDBDetailPanel", "TestFileDBDetailPanel", EnumsComponentsType.BaseDetailPanel, testFileDBDetailPanel);
					_this.addSubComponents(testFileDBDetailPanelComponentsInfo, false);
				}else {
					testFileDBDetailPanel = (TestFileDBDetailPanel) testFileDBDetailPanelComponentsInfo.getBasePanel();
				}
				boolean refreshData = testFileDBDetailPanel.refreshData(id);
				if (!refreshData) {//刷新失败
					showMessage("详情查看失败");
					return null;
				}
				dialogOpen("详情", 510, 500, testFileDBDetailPanelComponentsInfo);
				
				return testFileDBDetailPanelComponentsInfo;
			}

			@Override
			public JPanel reloadData(Map<String, Object> parameters) {
				return _this.reloadData(parameters);
			}
			
		};
	}
	
}
