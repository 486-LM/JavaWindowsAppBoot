package com.tb.pro.main.sys;

import com.coolsn.modules.tb.fileDB.DBHandle;
import com.coolsn.modules.tb.tbToolsCommonUtils.model.result.TbToolsCommonResult;
import com.tb.pro.common.dbmodel.fileDBModel.FileDbBuild;
import com.tb.pro.main.common.BaseFormPanel;
import com.tb.pro.main.common.BasePanel;
import com.tb.pro.main.entity.ComponentsInfo;
import com.tb.pro.utils.LogUtils;

/**
 * 登录表单
 * @author tb
 *
 */
public class FileDBInfoFormPanel extends BaseFormPanel{
	
	public FileDBInfoFormPanel(String instanceName, ComponentsInfo parent, ComponentsInfo box, boolean followBox) {
		super(instanceName, parent, box, followBox);
	}



	/*
	@Override
	public void tAddListener() {
		
		((JButton)getComponent("fileDBPathButton")).addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {

				if (parameters == null) {
					parameters = new HashMap<String,Object>();
				}
				
				LogUtils.log(objName+" query parameters is : "+parameters,this.getClass());

				String fileDBPath = (String) parameters.get("file_db_path");
				
				
				if (StringUtils.isBlank(fileDBPath)) {
					//showMessage("文件数据库路径不能为空！"); return; 
					fileDBPath = "C:\\Users\\Think\\Desktop\\fileDB_test.txt";
				}
				 
				
				FileDbBuild.init(fileDBPath);
				
				FileDBInfoFormPanel loginPanel = (FileDBInfoFormPanel)parent;
				JDialog jDialog = (JDialog) loginPanel.getComponent("dialog");
				jDialog.dispose();
			}
		});
		
	}
	*/

	
	@Override
	protected BasePanel getForm(String name, ComponentsInfo parent, ComponentsInfo box) {
		BasePanel basePanel = new BasePanel(name,parent,box,true) {

			@Override
			protected void addCompont() {
				this.addFileButtonFieldComponent("file_db_path", "文件路径");
			}
			
		};
		return basePanel;
	}


	public void dialog() {
		dialogOpen("文件数据库信息", 280, 190, thisComponentsInfo,false);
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
			LogUtils.error("文件数据库初始化失败！文件路径：【"+fileDBPath+"】", this.getClass());
		}
		
		dialogDispose();
	}
}
