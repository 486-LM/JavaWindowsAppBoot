package com.tb.pro.main.sys;

import java.util.List;

import com.coolsn.modules.tb.fileDB.DBHandle;
import com.coolsn.modules.tb.tbToolsCommonUtils.model.result.TbToolsCommonResult;
import com.google.common.collect.Lists;
import com.tb.pro.common.dbmodel.fileDBModel.FileDbBuild;
import com.tb.pro.main.common.BaseFormPanel;
import com.tb.pro.main.common.BasePanel;
import com.tb.pro.main.common.enums.EnumsComponentsType;
import com.tb.pro.main.entity.ComponentsInfo;
import com.tb.pro.main.entity.ComponentsSimpleInfo;
import com.tb.pro.utils.LogUtils;

/**
 * 登录表单
 * @author tb
 *
 */
public class FileDBInfoFormPanel extends BaseFormPanel{
	
	public FileDBInfoFormPanel(String instanceName, ComponentsInfo parent, ComponentsInfo box, Boolean followBox) {
		super(instanceName, parent, box, followBox,null);
	}
	
	@Override
	protected void init() {
		this.width = 280;
		this.height = 190;
		super.init();
	}



	@Override
	protected BasePanel getForm(String name, ComponentsInfo parent, ComponentsInfo box) {
		BasePanel basePanel = new BasePanel(name,parent,box,true) {

			@Override
			protected void addCompont() {
				
				List<List<ComponentsSimpleInfo>> items = Lists.newArrayList();
				items.add(Lists.newArrayList(ComponentsSimpleInfo.init("file_db_path", "文件路径",EnumsComponentsType.ButtonFileLabel),null));
				/*
				items.add(Lists.newArrayList(
						ComponentsSimpleInfo.init("file_db_path2", "测试",EnumsComponentsType.TextLabel)
						,ComponentsSimpleInfo.init("file_db_path3", "按钮",EnumsComponentsType.ButtonNormal)
						)
						);
				*/
				this.addOwnDefinedComponentLines(items);
			}
			
		};
		return basePanel;
	}


	public void dialog() {
		dialogOpen("文件数据库信息", width, height, thisComponentsInfo,false);
	}

	@Override
	protected void dialogClosing() {
		
		//showMessage("点击了关闭");
		System.exit(0);
	}

	@Override
	protected void submitButtonClick(String name,Object value) {
		
		Object fileDBPath = getParamenters("file_db_path");
		
		if (value == null) {
			//showMessage("文件数据库路径不能为空！"); return; 
			fileDBPath = "C:\\Users\\Think\\Desktop\\fileDB_test.txt";
		}
		
		TbToolsCommonResult<DBHandle>  tbR = FileDbBuild.init(fileDBPath.toString());
		if (!tbR.isSuccess()) {
			LogUtils.error(thisComponentsInfo,"文件数据库初始化失败！文件路径：【"+fileDBPath+"】", this.getClass(),null);
		}
		
		dialogDispose();
	}
}
