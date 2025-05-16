package com.tb.pro.main.sys;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JTextField;

import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;

import com.tb.pro.common.CommonTextField;
import com.tb.pro.common.dbmodel.fileDBModel.FileDbBuild;
import com.tb.pro.main.common.BaseFormPanel;
import com.tb.pro.main.common.BasePanel;
import com.tb.pro.main.common.enums.EnumsComponentsNameSuffix;
import com.tb.pro.utils.JButtonUtils;

/**
 * 登录表单
 * @author tb
 *
 */
public class LogInfoPanel extends BaseFormPanel{

	private Logger logger = Logger.getLogger(LogInfoPanel.class);
	private String objName = this.getClass().getName();
	
	/**
	 * 是否登录成功，默认失败
	 */
	public boolean loginSuccess = false;

	public LogInfoPanel(Object parent) {
		super(parent);
	}
	
	@Override
	protected void init() {
		
	}
	
	@Override
	protected void addCompont() {
		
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
				((BaseFormPanel)parent).setComponent("LogInfoPanel_fileDBPathButton", saveButton);
				jPanel.add(saveButton);
			}
			
		};
		
		setComponent("LogInfoPanel_formPanel", formPanel);
		setComponent("LogInfoPanel_buttonPanel", buttonPanel);
		
		formPanel.setBorder();
		buttonPanel.setBorder();
		
		jPanel.add(formPanel.getPanel(),BorderLayout.CENTER);
		jPanel.add(buttonPanel.getPanel(),BorderLayout.SOUTH);
		
	}
	
	@Override
	public void tAddListener() {
		
		((JButton)getComponent("LogInfoPanel_fileDBPathButton")).addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {

				if (parameters == null) {
					parameters = new HashMap<String,Object>();
				}
				
				for(String name : formComponentNames) {
					
					CommonTextField commonTextField = (CommonTextField) getComponent(name,EnumsComponentsNameSuffix.TextField);
					JTextField tf = commonTextField.gettField();
					String value = tf.getText();

					parameters.put(name, value);
				}

				logger.info(objName+" query parameters is : "+parameters);

				String fileDBPath = (String) parameters.get("file_db_path");
				
				
				if (StringUtils.isBlank(fileDBPath)) {
					showMessage("文件数据库路径不能为空！"); return; 
				}
				 
				
				FileDbBuild.init(fileDBPath);
				
				LogInfoPanel loginPanel = (LogInfoPanel)parent;
				JDialog jDialog = (JDialog) loginPanel.getComponent("dialog");
				jDialog.dispose();
			}
		});
		
	}

	
	public void dialog() {
		LogInfoPanel fileDBInfoFormPanel = new LogInfoPanel(this);
		dialogOpen("文件数据库信息", 280, 190, fileDBInfoFormPanel,false);
	}
	
	@Override
	protected void dialogClosing() {
		
		//showMessage("点击了关闭");
		System.exit(0);
	}
}
