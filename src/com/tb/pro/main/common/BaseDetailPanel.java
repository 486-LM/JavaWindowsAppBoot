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

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.Border;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;

import com.tb.pro.common.CommonTextField;
import com.tb.pro.main.common.enums.EnumsComponentsNameSuffix;
import com.tb.pro.utils.JButtonUtils;
import com.tb.pro.utils.JTableUtils;
import com.tb.pro.utils.LogUtils;

import net.sf.json.JSONObject;

public class BaseDetailPanel extends BasePanel{

	private Logger logger = Logger.getLogger(BaseDetailPanel.class);
	private String objName = this.getClass().getName();
	
	//文本控件名
	public List<String> formComponentNames = new ArrayList<String>(); 
	//按钮控件
	public List<String> buttonComponentNames = new ArrayList<String>(); 
	//当前数据
	private Map<String, Object> detailData = new HashMap<String, Object>();
	/**
	 * @param parent panel的父级窗口对象
	 * @param width  panel的宽
	 * @param height panel的高
	 */
	public BaseDetailPanel(Object parent) {
		
		super(parent);
		
	}

	public JPanel getPanel() {
		
		if (jPanel != null) {
			return jPanel;
		}
		
		//默认的初始化
		JPanel panel = new JPanel();
		panel.setSize(500, 500);
		//panel.setLayout(new BorderLayout());
		panel.setLayout(new FlowLayout(FlowLayout.LEFT));
		Border border = BorderFactory.createEtchedBorder();
		panel.setBorder(border);
		jPanel = panel;
		
		init();
		tAddComponent();
		addCompont();
		
		addListener();
		tAddListener();
		refreshData();
		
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
		
		BasePanel detailPanel = this;
		
		BasePanel itemPanel = new BasePanel(detailPanel) {
			
			@Override
			protected void addCompont() {
				
				JLabel bl1=new JLabel(labelName);
				
				bl1.setFont(new Font("宋体",Font.BOLD,15));
				bl1.setForeground(Color.blue);
				bl1.setPreferredSize(new Dimension(100, 25));
				getDetailPanel().setComponent(name,EnumsComponentsNameSuffix.TextLabel, bl1);
				
				jPanel.add(bl1,BorderLayout.WEST);
				
				CommonTextField commonTextField = new CommonTextField();
				commonTextField.setReplaceValue(replaceValue);
				JTextField tField = commonTextField.gettField();
				tField.setEditable(false);
				
				jPanel.add(tField,BorderLayout.EAST);
				getDetailPanel().setComponent(name,EnumsComponentsNameSuffix.TextField, commonTextField);
				formComponentNames.add(name);
				jPanel.repaint();
			}
		};
		
		itemPanel.setBorder();
		detailPanel.jPanel.add(itemPanel.getPanel());
		detailPanel.jPanel.repaint();
		
	}
	
	/**
	 * 添加表格
	 * @param name 组件名
	 * @param tableData 表格数据
	 */
	protected void addTableComponent(String name,JTable jTable) {
		
		BasePanel detailPanel = this;
		
		
		
		BaseTablePanel itemPanel = new BaseTablePanel(detailPanel) {
			
			@Override
			protected JTable getDataTable() {
				//jTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
				return jTable;
			}

			@Override
			protected void init() {
				//不显示右键菜单
				//this.setShowButtons(null);
			}
			
		};
		/*
		jTable.setBackground(Color.green);
		
		JPanel panel = new JPanel();
		panel.setLayout(new BorderLayout());
		panel.setVisible(false);
		panel.setSize( width, height);
		Border border = BorderFactory.createEtchedBorder();
		panel.setBorder(border);
		panel.setBackground(Color.red);
		
		//JScrollPane jScrollPane = JTableUtils.getJScrollPaneTable(jTable, width, height);
		//jScrollPane.setBackground(Color.blue);
		
		//panel.add(jScrollPane);
		*/
		addTableComponent(itemPanel);
		
	}
	
	/**
	 * 添加表格
	 * @param name 组件名
	 * @param tableData 表格数据
	 */
	protected void addTableComponent(BaseTablePanel tbBaseTablePanel) {
		
		BasePanel detailPanel = this;
		
		detailPanel.getPanel().add(tbBaseTablePanel.getPanel());
		detailPanel.jPanel.repaint();
		
	}
	
	
	/**
	 * 添加按钮
	 * @param name 查询字段名
	 * @param labelName label显示字符串
	 * @param replaceValue 替换内容
	 */
	protected void addFileButtonFieldComponent(String name,String labelName) {
		
		BasePanel detailPanel = this;
		
		BasePanel itemPanel = new BasePanel(detailPanel) {
			
			@Override
			protected void addCompont() {
				
				JLabel bl1=new JLabel(labelName);
				
				bl1.setFont(new Font("宋体",Font.BOLD,15));
				bl1.setForeground(Color.blue);
				bl1.setPreferredSize(new Dimension(100, 25));
				getDetailPanel().setComponent(name,EnumsComponentsNameSuffix.TextLabel, bl1);
				
				jPanel.add(bl1,BorderLayout.WEST);
				
				JButton fileButton = JButtonUtils.getButton("文件", Color.LIGHT_GRAY);
				jPanel.add(fileButton,BorderLayout.EAST);
				getDetailPanel().setComponent(name,EnumsComponentsNameSuffix.FileButtonField, fileButton);
				buttonComponentNames.add(name);
				jPanel.repaint();
			}
		};
		
		itemPanel.setBorder();
		detailPanel.jPanel.add(itemPanel.getPanel());
		detailPanel.jPanel.repaint();
		
	}
	
	/**
	 * 添加按钮
	 * @param name 查询字段名
	 * @param labelName label显示字符串
	 * @param replaceValue 替换内容
	 */
	protected void addNormalButtonFieldComponent(String name,String labelName) {
		
		BasePanel detailPanel = this;
		
		BasePanel itemPanel = new BasePanel(detailPanel) {
			
			@Override
			protected void addCompont() {
				
				JButton fileButton = JButtonUtils.getButton(labelName, Color.LIGHT_GRAY);
				jPanel.add(fileButton,BorderLayout.EAST);
				getDetailPanel().setComponent(name,EnumsComponentsNameSuffix.ButtonField, fileButton);
				buttonComponentNames.add(name);
				jPanel.repaint();
			}
		};
		
		itemPanel.setBorder();
		detailPanel.jPanel.add(itemPanel.getPanel());
		detailPanel.jPanel.repaint();
		
	}
	
	public void tAddComponent() {
		
		this.setBorder();
		
		jPanel.repaint();
	}
	/**
	 * 根据id获取数据的业务逻辑实现
	 * @throws SQLException 
	 */
	protected Map<String, Object> getData(String id){return null;};
	/**
	 * 刷新表单数据
	 * @return
	 */
	public boolean refreshData() {
		
		String id = (String) getParamenters("id");
		if (StringUtils.isBlank(id)) {//为空，新增
			return true;
		}
		
		detailData = getData(id);

		for(String name : formComponentNames) {
			
			if (detailData.containsKey(name)) {
				Object value = detailData.get(name);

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
		
		
		
	}
	
	public String getId() {
		return (String) getParamenters("id");
	}
	
	/**
	 * 获取数值
	 * @return
	 */
	public Object getValue(String name) {
		if (detailData.containsKey(name)) {
			return detailData.get(name);
		}else {
			LogUtils.error("未找到【"+name+"】对应的数据，当前数据为："+JSONObject.fromObject(detailData), this.getClass());
			return "";
		}
	}

	@Override
	protected void addListener() {

		/**
		 * 按钮监听
		 */
		for(String name : buttonComponentNames) {
			
			boolean beFileButton = false;
			
			JButton jButton = (JButton) getComponent(name,EnumsComponentsNameSuffix.ButtonField);
			if (jButton == null) {
				jButton = (JButton) getComponent(name,EnumsComponentsNameSuffix.FileButtonField);
				beFileButton = true;
			}
			
			LogUtils.log("初始化按钮"+name+"监听事件， 从 ["+this.getClass().getName()+"]", this.getClass());
			final boolean beFileButtonFinal = beFileButton;
			jButton.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					LogUtils.log("点击了按钮"+name, this.getClass());
					Object value = "";
					
					if (beFileButtonFinal) {
						JFileChooser fileChooser = new JFileChooser();
		                int returnValue = fileChooser.showOpenDialog(null); // 显示文件选择对话框
		                if (returnValue == JFileChooser.APPROVE_OPTION) {
		                    File selectedFile = fileChooser.getSelectedFile();
		                    value = selectedFile.getAbsolutePath();
							parameters.put(name, value);
		                }
					}
					
					buttonClick(name, value);
				}
			});
		}
		super.addListener();
	}

	/**
	 * 
	 * 按钮点击事件
	 * @param name 按钮名称
	 * @param value 附带值
	 */
	protected void buttonClick(String name,Object value) {
		
	}
	
}
