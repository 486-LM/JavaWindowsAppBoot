package com.tb.pro.main.sys;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JTextField;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;

import com.tb.pro.common.BaseFormPanel;
import com.tb.pro.common.BasePanel;
import com.tb.pro.common.CommonTextField;
import com.tb.pro.common.Constant;
import com.tb.pro.common.dbmodel.fileDBModel.FileDbBuild;
import com.tb.pro.utils.JButtonUtils;

/**
 * 登录表单
 * @author tb
 *
 */
public class FileDBInfoFormPanel extends BaseFormPanel{

	private Logger logger = Logger.getLogger(FileDBInfoFormPanel.class);
	private String objName = this.getClass().getName();
	
	/**
	 * 是否登录成功，默认失败
	 */
	public boolean loginSuccess = false;

	public FileDBInfoFormPanel(Object parent) {
		super(parent);
		// TODO Auto-generated constructor stub
	}
	
	@Override
	protected void init() {
		
	}
	
	@Override
	protected void addCompont() {
		
		//添加表单需要显示的字段
		addTextFieldComponent("file_db_path", "文件库路径");
		
	}
	
	@Override
	public void tAddComponent() {
		
		BasePanel formPanel = new BasePanel(this) {};
		
		BasePanel buttonPanel = new BasePanel(this) {
			
			@Override
			protected void init() {
				jPanel.setLayout(new FlowLayout(1));
			}
			
			@Override
			protected void addCompont() {
				// TODO Auto-generated method stub
				
				JButton saveButton = JButtonUtils.getButton("确定", Color.LIGHT_GRAY);
				((BaseFormPanel)parent).setComponent("fileDBPathButton", saveButton);
				jPanel.add(saveButton);
			}
			
		};
		
		setComponent("formPanel", formPanel);
		setComponent("buttonPanel", buttonPanel);
		
		formPanel.setBorder();
		buttonPanel.setBorder();
		
		jPanel.add(formPanel.getPanel(),BorderLayout.CENTER);
		jPanel.add(buttonPanel.getPanel(),BorderLayout.SOUTH);
		
	}
	
	@Override
	public void tAddListener() {
		
		((JButton)getComponent("fileDBPathButton")).addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {

				if (parameters == null) {
					parameters = new HashMap<String,Object>();
				}
				
				for(String name : formComponentNames) {
					
					CommonTextField commonTextField = (CommonTextField) getComponent(name+"TextField");
					JTextField tf = commonTextField.gettField();
					String value = tf.getText();

					parameters.put(name, value);
				}

				logger.info(objName+" query parameters is : "+parameters);

				String fileDBPath = (String) parameters.get("file_db_path");
				
				/*
				 * if (StringUtils.isBlank(fileDBPath)) { showMessage("文件数据库路径不能为空！"); return; }
				 */
				fileDBPath = "C:\\Users\\Think\\Desktop\\testdb.txt";
				
				FileDbBuild.init(fileDBPath);
				
				FileDBInfoFormPanel loginPanel = (FileDBInfoFormPanel)parent;
				JDialog jDialog = (JDialog) loginPanel.getComponent("dialog");
				jDialog.dispose();
			}
		});
		
	}

	
	public void dialog() {
		FileDBInfoFormPanel fileDBInfoFormPanel = new FileDBInfoFormPanel(this);
		dialogOpen("文件数据库信息", 280, 190, fileDBInfoFormPanel,false);
	}
	
	@Override
	protected void dialogClosing() {
		
		//showMessage("点击了关闭");
		System.exit(0);
	}

	@Override
	protected int insertData(Map<String, Object> parameters) throws SQLException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	protected int updateData(Map<String, Object> parameters) throws SQLException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	protected Map<String, Object> getData(String id) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

}
