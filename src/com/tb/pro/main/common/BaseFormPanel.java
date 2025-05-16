package com.tb.pro.main.common;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.Border;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;

import com.tb.pro.common.CommonTextField;
import com.tb.pro.main.common.enums.EnumsComponentsNameSuffix;
import com.tb.pro.utils.JButtonUtils;
import com.tb.pro.utils.LogUtils;

public class BaseFormPanel extends BasePanel{

	private Logger logger = Logger.getLogger(BaseFormPanel.class);
	private String objName = this.getClass().getName();
	
	//文本控件名
	public List<String> formComponentNames = new ArrayList<String>(); 
	//按钮控件
	public List<String> buttonComponentNames = new ArrayList<String>(); 
	/**
	 * @param parent panel的父级窗口对象
	 * @param width  panel的宽
	 * @param height panel的高
	 */
	public BaseFormPanel(Object parent) {
		
		super(parent);
		
	}

	public JPanel getPanel() {
		
		if (jPanel != null) {
			return jPanel;
		}
		
		//默认的初始化
		JPanel panel = new JPanel();
		panel.setLayout(new BorderLayout());
		panel.setVisible(false);
		Border border = BorderFactory.createEtchedBorder();
		panel.setBorder(border);
		jPanel = panel;
		
		init();
		tAddComponent();
		addCompont();
		
		addListener();
		tAddListener();
		refreshData();
		
		jPanel.setVisible(true);
		return jPanel;
	};
	/**
	 * 添加输入框
	 * @param name 查询字段名
	 * @param labelName label显示字符串
	 */
	protected void addTextFieldComponent(String name,String labelName) {
		addTextFieldComponent(name,labelName,"");
	}
	/**
	 * 添加输入框
	 * @param name 查询字段名
	 * @param labelName label显示字符串
	 * @param replaceValue 替换内容
	 */
	protected void addTextFieldComponent(String name,String labelName,String replaceValue) {
		
		BasePanel formPanel = (BasePanel) getComponent("formPanel");
		
		BasePanel itemPanel = new BasePanel(formPanel) {
			
			@Override
			protected void addCompont() {
				
				JLabel bl1=new JLabel(labelName);
				
				bl1.setFont(new Font("宋体",Font.BOLD,15));
				bl1.setForeground(Color.blue);
				bl1.setPreferredSize(new Dimension(100, 25));
				getFormPanel().setComponent(name,EnumsComponentsNameSuffix.TextLabel, bl1);
				
				jPanel.add(bl1,BorderLayout.WEST);
				
				CommonTextField commonTextField = new CommonTextField();
				commonTextField.setReplaceValue(replaceValue);
				JTextField tField = commonTextField.gettField();
				
				jPanel.add(tField,BorderLayout.EAST);
				getFormPanel().setComponent(name,EnumsComponentsNameSuffix.TextField, commonTextField);
				formComponentNames.add(name);
				jPanel.repaint();
			}
		};
		
		itemPanel.setBorder();
		formPanel.jPanel.add(itemPanel.getPanel());
		formPanel.jPanel.repaint();
		
	}
	
	/**
	 * 添加输入框
	 * @param name 查询字段名
	 * @param labelName label显示字符串
	 * @param replaceValue 替换内容
	 */
	protected void addButtonFieldComponent(String name,String labelName) {
		
		BasePanel formPanel = (BasePanel) getComponent("formPanel");
		
		BasePanel itemPanel = new BasePanel(formPanel) {
			
			@Override
			protected void addCompont() {
				
				JLabel bl1=new JLabel(labelName);
				
				bl1.setFont(new Font("宋体",Font.BOLD,15));
				bl1.setForeground(Color.blue);
				bl1.setPreferredSize(new Dimension(100, 25));
				getFormPanel().setComponent(name,EnumsComponentsNameSuffix.TextLabel, bl1);
				
				jPanel.add(bl1,BorderLayout.WEST);
				
				JButton fileButton = JButtonUtils.getButton("文件", Color.LIGHT_GRAY);
				jPanel.add(fileButton,BorderLayout.EAST);
				getFormPanel().setComponent(name,EnumsComponentsNameSuffix.ButtonField, fileButton);
				buttonComponentNames.add(name);
				jPanel.repaint();
			}
		};
		
		itemPanel.setBorder();
		formPanel.jPanel.add(itemPanel.getPanel());
		formPanel.jPanel.repaint();
		
	}
	
	public void tAddComponent() {
		
		BasePanel formPanel = new BasePanel(this) {};
		
		BasePanel buttonPanel = new BasePanel(this) {
			
			@Override
			protected void init() {
				jPanel.setLayout(new FlowLayout(1));
			}
			
			@Override
			protected void addCompont() {
				JButton saveButton = JButtonUtils.getButton("保存", Color.LIGHT_GRAY);
				getFormPanel().setComponent("saveButton", saveButton);
				jPanel.add(saveButton);
			}
			
		};
		
		setComponent("formPanel", formPanel);
		setComponent("buttonPanel", buttonPanel);
		
		formPanel.setBorder();
		buttonPanel.setBorder();
		
		jPanel.add(formPanel.getPanel(),BorderLayout.CENTER);
		jPanel.add(buttonPanel.getPanel(),BorderLayout.SOUTH);
		jPanel.repaint();
	}
	/**
	 * 新增的业务逻辑实现
	 * @throws SQLException 
	 */
	protected int insertData(Map<String,Object> parameters) {return 0;};
	/**
	 * 修改的业务逻辑实现
	 * @throws SQLException 
	 */
	protected int updateData(Map<String,Object> parameters) {return 0;};
	/**
	 * 根据id获取数据的业务逻辑实现
	 * @throws SQLException 
	 */
	protected Map<String, Object> getData(String id){return null;};
	/**
	 * 清空输入
	 */
	public void clearForm() {
		
		for(String name : formComponentNames) {
			
			CommonTextField tf = (CommonTextField) getComponent(name,EnumsComponentsNameSuffix.TextField);
			tf.gettField().setText("");
		}
		
	}
	/**
	 * 刷新表单数据
	 * @return
	 */
	public boolean refreshData() {
		
		String id = (String) getParamenters("id");
		if (StringUtils.isBlank(id)) {//为空，新增
			return true;
		}
		
		Map<String, Object> bean = getData(id);

		for(String name : formComponentNames) {
			
			if (bean.containsKey(name)) {
				Object value = bean.get(name);

				CommonTextField commonTextField = (CommonTextField) getComponent(name,EnumsComponentsNameSuffix.TextField);
				JTextField tf = commonTextField.gettField();
				String replaceValue = commonTextField.getReplaceValue();
				commonTextField.setRealValue(value.toString());
				if (StringUtils.isNotBlank(replaceValue)) {
					value = replaceValue;
				}
				tf.setText(value == null ?"":value.toString());
			}
		}
		
		return true;
	}
	public void tAddListener() {
		
		((JButton)getComponent("saveButton")).addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {

				if (parameters == null) {
					parameters = new HashMap<String,Object>();
				}
				
				for(String name : formComponentNames) {
					
					CommonTextField commonTextField = (CommonTextField) getComponent(name,EnumsComponentsNameSuffix.TextField);
					String realValue = commonTextField.getRealValue();
					String tValue = commonTextField.gettField().getText();
					if (tValue.equals(commonTextField.getReplaceValue())) {
						//没有做修改，将值设置为真实值
						tValue = realValue;
					}

					parameters.put(name, tValue);
				}

				logger.info(objName+" query parameters is : "+parameters);
				if (!parameters.containsKey("id")) {//新增
					
					parameters.put("id", UUID.randomUUID().toString().replaceAll("-", "").toLowerCase());

					if (insertData(parameters)>0) {
						showMessage("添加数据成功");
						clearForm();
					}else{
						showMessage("添加数据失败");
					};
				}else {//修改
					
					if (updateData(parameters)>0) {
						showMessage("修改数据成功");
					}else{
						showMessage("修改数据失败");
					};
					
				}

				BaseListPanel listPanel = getListPanel();
				JDialog jDialog = (JDialog) listPanel.getComponent("dialog");
				jDialog.dispose();
				
				listPanel.getTablePanel().reloadData();
			}
		});
		
	}

	@Override
	protected void addListener() {

		/**
		 * 按钮监听
		 */
		for(String name : buttonComponentNames) {
			
			JButton jButton = (JButton) getComponent(name,EnumsComponentsNameSuffix.ButtonField);
			LogUtils.log("初始化按钮"+name+"监听事件， 从 ["+this.getClass().getName()+"]", this.getClass());
			jButton.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					LogUtils.log("点击了按钮"+name, this.getClass());
					JFileChooser fileChooser = new JFileChooser();
	                int returnValue = fileChooser.showOpenDialog(null); // 显示文件选择对话框
	                if (returnValue == JFileChooser.APPROVE_OPTION) {
	                    File selectedFile = fileChooser.getSelectedFile();
						parameters.put(name, selectedFile.getAbsolutePath());
	                }
				}
			});
		}
		super.addListener();
	}

	
	
}
