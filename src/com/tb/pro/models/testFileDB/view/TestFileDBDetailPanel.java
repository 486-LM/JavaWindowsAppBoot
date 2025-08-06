package com.tb.pro.models.testFileDB.view;

import java.util.List;
import java.util.Map;

import javax.swing.JTable;

import org.apache.commons.lang3.StringUtils;

import com.coolsn.modules.tb.tbToolsCommonUtils.model.result.TbToolsCommonResult;
import com.google.common.collect.Lists;
import com.tb.pro.main.common.BaseDetailPanel;
import com.tb.pro.main.common.BaseTablePanel;
import com.tb.pro.main.common.enums.EnumsComponentsType;
import com.tb.pro.main.entity.ComponentsInfo;
import com.tb.pro.main.entity.ComponentsSimpleInfo;
import com.tb.pro.main.entity.TableMenuEntity;
import com.tb.pro.models.testFileDB.dao.TestFileDao;
import com.tb.pro.utils.JTableUtils;
import com.tb.pro.utils.LogUtils;

import net.sf.json.JSONArray;

/**
 * 
 * @author tb
 *
 */
public class TestFileDBDetailPanel extends BaseDetailPanel{
	
	private TestFileDao testFileDao;

	public TestFileDBDetailPanel(String instanceName, ComponentsInfo parent, ComponentsInfo box, Boolean followBox,Map<String, Object> parameters) {
		super(instanceName, parent, box, followBox,parameters);
	}

	@Override
	protected void init() {
		width = 500;
		height = 500;
		testFileDao = new TestFileDao();
		super.init();
	}
	
	@Override 
	protected void addCompont() {
		
		List<List<ComponentsSimpleInfo>> items = Lists.newArrayList();
		items.add(Lists.newArrayList(
				ComponentsSimpleInfo.init("name", "名称",EnumsComponentsType.TextLabel)
				,ComponentsSimpleInfo.init("sort", "排序",EnumsComponentsType.TextLabel)
				));
		items.add(Lists.newArrayList(
				null
				,ComponentsSimpleInfo.init("id", "id",EnumsComponentsType.TextLabel)
				));
		
		addOwnDefinedComponentLines(items);
		
		//LogUtils.log("name="+getValue("name"), this.getClass());
		
		BaseTablePanel detailTablePanel = new BaseTablePanel("detailTablePanel",thisComponentsInfo,subBoxBasePanel,true) {
			
			@Override
			protected void init() {
				super.init();
				this.showButtons.add(TableMenuEntity.init("dddd", "猜猜看", true,Lists.newArrayList(0,1,2)));
			}

			@Override
			protected void menuClick(String code, List<Object> datas) {
				if (StringUtils.equals("dddd", code)) {
					showMessage(""+JSONArray.fromObject(datas));
				}
			}

			@Override
			protected JTable getDataTable(Map<String, Object> parameters) {

				TbToolsCommonResult<List<Map<String, Object>>> bean = testFileDao.findList(null);
				if (!bean.isSuccess()) {
					LogUtils.error(this.thisComponentsInfo,"获取数据失败："+bean.getMessage(), this.getClass());
				}
				List<Map<String, Object>> dataList = bean.getData();
				dataList.addAll(dataList);
				JTable jTable = JTableUtils.getTable(new Object[] {"id","名称","排序"}, new String[] {"id","name","sort"}
				, 0, dataList,3);
				jTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
				
				return jTable;
			}
			
			
		};
		addSubComponents(detailTablePanel.thisComponentsInfo, true);
		
		BaseTablePanel detailTablePanel2 = new BaseTablePanel("detailTablePanel2",thisComponentsInfo,subBoxBasePanel,true) {
			
			@Override
			protected void init() {
				super.init();
				this.showButtons.add(TableMenuEntity.init("dddd", "猜猜看", true,Lists.newArrayList(0,1,2)));
			}

			@Override
			protected void menuClick(String code, List<Object> datas) {
				if (StringUtils.equals("dddd", code)) {
					showMessage(""+JSONArray.fromObject(datas));
				}
			}

			@Override
			protected JTable getDataTable(Map<String, Object> parameters) {

				TbToolsCommonResult<List<Map<String, Object>>> bean = testFileDao.findList(null);
				if (!bean.isSuccess()) {
					LogUtils.error(this.thisComponentsInfo,"获取数据失败："+bean.getMessage(), this.getClass());
				}
				List<Map<String, Object>> dataList = bean.getData();
				dataList.addAll(dataList);
				JTable jTable = JTableUtils.getTable(new Object[] {"id","名称","排序"}, new String[] {"id","name","sort"}
				, 0, dataList);
				//jTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
				
				return jTable;
			}
			
			
		};
		addSubComponents(detailTablePanel2.thisComponentsInfo, true);
		
		addFileButtonFieldComponent("fileButton", "文件");
		addNormalButtonFieldComponent("normalButton", "按钮");

		super.addCompont();
	}

	@Override
	protected Map<String, Object> getData(String id){
		
		TbToolsCommonResult<Map<String, Object>> bean = testFileDao.get(id);
		if (!bean.isSuccess()) {
			LogUtils.error(this.thisComponentsInfo,"获取数据失败："+bean.getMessage(), this.getClass());
		}
		return bean.getData();
	}
	
	
	
	@Override
	protected void buttonClick(String name, Object value) {
		LogUtils.log("buttonClick-->name："+name+"，value："+value, this.getClass());
	}

	
}
