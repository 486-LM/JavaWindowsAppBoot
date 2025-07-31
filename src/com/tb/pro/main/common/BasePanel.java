package com.tb.pro.main.common;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.Border;

import org.apache.commons.lang.StringUtils;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.tb.pro.Main;
import com.tb.pro.common.CommonTextField;
import com.tb.pro.main.common.enums.EnumsComponentsType;
import com.tb.pro.main.entity.ComponentsInfo;
import com.tb.pro.main.entity.ComponentsSimpleInfo;
import com.tb.pro.utils.IdGenUtils;
import com.tb.pro.utils.JButtonUtils;
import com.tb.pro.utils.LogUtils;

import net.sf.json.JSONObject;

/**
 * panel 公共父类
 * @author tb
 *
 */
public abstract class BasePanel extends BaseDialog{
	
	protected int width = 800;
	protected int height = 100;
	protected int x = 0;
	protected int y = 0;
	
	/**
	 * 上下文全basePanel实例
	 */
	private Map<String, ComponentsInfo> allComponentInstance = Main.allComponentInstance;
	
	protected JPanel jPanel;
	//父级窗口对象
	public ComponentsInfo parent;
	//当前组件所属的域
	protected ComponentsInfo boxBasePanel;
	//子组件所属的域，如果不指定那么就集成当前组件的容器
	public ComponentsInfo subBoxBasePanel;
	//当前组件的实例名称
	protected String instanceName;
	
	protected Map<String,Object> parameters = new HashMap<String,Object>();//请求参数
	/**
	 * boxBasePanel的组件实例
	 */
	protected Map<String,ComponentsInfo> componentsInfosMap = Maps.newHashMap();
	/**
	 * 同样是boxBasePanel的组件的实例，增加一个这个主要是有顺序用于页面布局以及后续其他方便使用
	 */
	//protected List<ComponentsInfo> componentsInfos = Lists.newArrayList();
	/**
	 * 本实例封装
	 */
	public ComponentsInfo thisComponentsInfo;
	/**
	 * 当前视图数据
	 */
	protected Map<String, Object> currentData = Maps.newHashMap();
	
	/**
	 * 
	 * @param instanceName 实例名称
	 * @param parent 父级
	 * @param box 所属容器组件
	 * @param followBox 子组件是否跟当前组件同容器
	 */
	public BasePanel(String instanceName,ComponentsInfo parent,ComponentsInfo box,Boolean followBox) {
		build(instanceName, parent, box, followBox, null);
	}
	
	/**
	 * 
	 * @param instanceName 实例名称
	 * @param parent 父级
	 * @param box 所属容器组件
	 * @param followBox 子组件是否跟当前组件同容器
	 */
	public BasePanel(String instanceName,ComponentsInfo parent,ComponentsInfo box,Boolean followBox,Map<String, Object> parameters) {
		build(instanceName, parent, box, followBox, parameters);
	}
	
	private void build(String instanceName,ComponentsInfo parent,ComponentsInfo box,Boolean followBox,Map<String, Object> parameters) {
		
		if (!followBox) {
			//新起了盒子
			LogUtils.log("   ", this.getClass());
			LogUtils.log(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>盒子 "+instanceName+"开始构建", this.getClass());
		}
		
		//默认的初始化
		JPanel panel = new JPanel();
		jPanel = panel;
		
		this.thisComponentsInfo = new ComponentsInfo(instanceName, instanceName, getEnumsComponentsType(this),parent,box,this);
		this.instanceName = instanceName;
		this.boxBasePanel = box;
		this.parent = parent;
		if (followBox) {
			this.subBoxBasePanel = box;
		}else {
			this.subBoxBasePanel = thisComponentsInfo;
		}
		this.componentsInfosMap = subBoxBasePanel != null ? subBoxBasePanel.getBasePanel().componentsInfosMap : componentsInfosMap;
		//this.componentsInfos = boxBasePanel != null ? boxBasePanel.componentsInfos : componentsInfos;
		this.parameters = subBoxBasePanel != null ? subBoxBasePanel.getBasePanel().parameters : this.parameters;
		
		if (parameters != null) {
			//带了参数，加入到盒子中
			this.parameters.putAll(parameters);
		}
		
		init();
		
		if (EnumsComponentsType.BaseDetailPanel.compareTo(this.thisComponentsInfo.getEnumsComponentsType()) == 0
				||	EnumsComponentsType.BaseFormPanel.compareTo(this.thisComponentsInfo.getEnumsComponentsType()) == 0
				) {
			//详情面板，根据id初始化数据
			if (parameters != null && parameters.containsKey("id")) {
				Map<String, Object> currentData = getData(getParamenters("id"));
				if (currentData != null) {
					this.parameters.putAll(currentData);
				}
			}
		}
		
		addCompont();
		//对组件进行赋值
		refreshData(this.parameters);
		
		addListener();

		if (!followBox) {
			//新起了盒子
			LogUtils.log(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>盒子 "+instanceName+"结束构建", this.getClass());
		}
	}

	public JPanel getPanel() {
		return jPanel;
	};
	
	/**
	 * panel初始化
	 */
	protected void init() {
		jPanel.setLocation(x, y);
		jPanel.setSize(new Dimension(width, height));
		jPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
		jPanel.setVisible(true);
		Border border = BorderFactory.createEtchedBorder();
		jPanel.setBorder(border);
	};
	
	protected void setBorder() {
		Border border = BorderFactory.createEtchedBorder();
		jPanel.setBorder(border);
	}
	
	/**
	 * 重置panel的大小位置
	 * @param x panel位置的起点x坐标
	 * @param y panel位置的起点y坐标
	 * @param width  panel的宽
	 * @param height panel的高
	 */
	public JPanel resize(int x,int y,int width,int height) {
		
		this.x = x;
		this.y = y;
		this.width = width;
		this.height = height;
		
		jPanel.setLocation(x,y);
		jPanel.setSize(width,height);
		jPanel.repaint();
		resize();
		
		
		return jPanel;
	};

	public ComponentsInfo addSubComponents(ComponentsInfo subComponentsInfo,boolean addToParent) {
		
		if (subComponentsInfo.getParent() == null) {
			subComponentsInfo.setParent(thisComponentsInfo);
		}
		if (subComponentsInfo.getBoxComponentsInfo() == null) {
			subComponentsInfo.setBoxComponentsInfo(subBoxBasePanel);
		}
		//
		BasePanel parentPanel = subComponentsInfo.getParent().getBasePanel();
		
		if (parentPanel != null) {
			if (addToParent) {
				
				subComponentsInfo.getParent().addSubCompoentsInfoList(subComponentsInfo);
				
				if (subComponentsInfo.getBasePanel() != null) {
					//
					JPanel subPanel = subComponentsInfo.getBasePanel().getPanel();
					//将子组件加入到容器中
					parentPanel.getPanel().add(subPanel);
				}else {
					//普通组件
					parentPanel.getPanel().add(subComponentsInfo.getComponent());
				}
				parentPanel.getPanel().repaint();
			}
		}
		
		setComponent(subComponentsInfo);
		
		return subComponentsInfo;
	}
	
	
	/**
	 * 放入控件对象
	 * @param name 控件命名
	 * @param component 控件对象
	 */
	public void setComponent(ComponentsInfo component) {

		if (component.getParent() == null) {
			component.setParent(thisComponentsInfo);
		}
		if (component.getBoxComponentsInfo() == null) {
			component.setBoxComponentsInfo(subBoxBasePanel);
		}
		
		String name = getInstaceName(component);
		if (componentsInfosMap.containsKey(name)) {
			LogUtils.error(component,"生成新的组件对象已经存在了："+name,this.getClass(),null);
			return;
		}else {
			LogUtils.log(component,"生成新的组件对象",this.getClass());
		}
		
		
		componentsInfosMap.put(name, component);
		allComponentInstance.put(name, component);
	}
	
	/**
	 * 获取实例
	 * @param instanceName 实例名称
	 * @return
	 */
	public static ComponentsInfo getComponent(String instanceName) {
		
		if (Main.allComponentInstance.containsKey(instanceName)) {
			ComponentsInfo componentsInfo = Main.allComponentInstance.get(instanceName);
			LogUtils.log(componentsInfo, "获取到实例", Main.class);
			return componentsInfo;
		}else {
			LogUtils.log("未找到【"+instanceName+"】对应的实例", Main.class);
			return null;
		}
		
	}
	
	/**
	 * 获取实例
	 * @param instanceName 实例名称
	 * @return
	 */
	public static ComponentsInfo getComponent(String name,EnumsComponentsType enumsComponentsType,ComponentsInfo box) {
		
		ComponentsInfo thisComponentsInfo = new ComponentsInfo(name, name, enumsComponentsType,null,box, null);
		String instanceName = getInstaceName(thisComponentsInfo);
		
		return getComponent(instanceName);
		
	}

	/**
	 * 获取实例
	 * @param instanceName 实例名称
	 * @return
	 */
	public ComponentsInfo getComponent(String name,EnumsComponentsType enumsComponentsType) {
		
		ComponentsInfo thisComponentsInfo = new ComponentsInfo(name, name, enumsComponentsType,null,subBoxBasePanel, null);
		String instanceName = getInstaceName(thisComponentsInfo);
		
		return getComponent(instanceName);
		
	}
	
	/*
	 * 获取，如果不存在则实例化
	 */
	@SuppressWarnings("unchecked")
	public static <T extends BasePanel> ComponentsInfo getComponentCreateIfNotExsit(String instanceName,Class<T> panelClass,EnumsComponentsType enumsComponentsType,ComponentsInfo parent,ComponentsInfo box,Map<String, Object> parameters) {
		
		T t = null;
		ComponentsInfo componentsInfo = getComponent(instanceName,enumsComponentsType, box);
		if (componentsInfo == null) {
			//还没有构建，进行构建
			try {
				t = panelClass.getDeclaredConstructor(String.class,ComponentsInfo.class,ComponentsInfo.class,Boolean.class,Map.class)
						.newInstance(instanceName,parent,box,false,parameters);
			} catch (Exception e) {
				LogUtils.error("获取对象实例化失败", BasePanel.class, e);
			}
			componentsInfo = t.thisComponentsInfo;
			parent.getBasePanel().addSubComponents(componentsInfo, true);
		}else {
			t = (T)componentsInfo.getBasePanel();
			//存在了，对数据进行刷新
			if (componentsInfo.getEnumsComponentsType().compareTo(EnumsComponentsType.BaseDetailPanel) == 0
					||	EnumsComponentsType.BaseFormPanel.compareTo(componentsInfo.getEnumsComponentsType()) == 0
					) {
				if (parameters != null && parameters.containsKey("id")) {
					t.refreshData(parameters.get("id").toString());
				}
			}
		}

		LogUtils.log(componentsInfo, "页面参数："+JSONObject.fromObject(parameters), t.getClass());
		LogUtils.log(componentsInfo.getBoxComponentsInfo(), "当前box所有可用数据："+JSONObject.fromObject(t.parameters), t.getClass());
		
		return componentsInfo;
	}
	
	/*
	 * 获取，如果不存在则实例化
	 */
	public static <T extends BasePanel> ComponentsInfo getComponentCreateIfNotExsit(String instanceName,Class<T> panelClass,EnumsComponentsType enumsComponentsType,ComponentsInfo parent,ComponentsInfo box) {
		return getComponentCreateIfNotExsit(instanceName, panelClass, enumsComponentsType, parent, box,null);
	}
	
	/**
	 * 添加自定义组件
	 * @param name
	 * @param labelName
	 */
	protected void addOwnDefinedComponentLine(List<ComponentsSimpleInfo> componentsSimpleInfos) {
		List<List<ComponentsSimpleInfo>> componentsSimpleInfoss = Lists.newArrayList();
		componentsSimpleInfoss.add(componentsSimpleInfos);
		addOwnDefinedComponentLines(componentsSimpleInfoss);
	}
	
	/**
	 * 添加自定义组件
	 * @param name
	 * @param labelName
	 */
	protected void addOwnDefinedComponentLines(List<List<ComponentsSimpleInfo>> componentsSimpleInfoss) {
		
		BasePanel itemPanel = new BasePanel(componentsSimpleInfoss.get(0).get(0).getName()+"_line",thisComponentsInfo,subBoxBasePanel,true) {
			
			@Override
			protected void init() {
				super.init();
				this.jPanel.setLayout(new GridLayout(componentsSimpleInfoss.size(),componentsSimpleInfoss.get(0).size()));
			}

			@Override
			protected void addCompont() {
				
				for (int i = 0; i < componentsSimpleInfoss.size(); i++) {
					List<ComponentsSimpleInfo> componentsSimpleInfos = componentsSimpleInfoss.get(i);
					for (int j = 0; j < componentsSimpleInfos.size(); j++) {
						ComponentsSimpleInfo componentsSimpleInfo = componentsSimpleInfos.get(j);
						if (componentsSimpleInfo != null) {
							
							BasePanel basePanel = null;
							//添加组件类型
							EnumsComponentsType enumsComponentsType = componentsSimpleInfo.getEnumsComponentsType();
							if (enumsComponentsType.compareTo(EnumsComponentsType.ButtonFileLabel) == 0) {
								//选择文件
								basePanel = getFileButtonFieldComponent(componentsSimpleInfo.getName(), componentsSimpleInfo.getLabel(),this.thisComponentsInfo,subBoxBasePanel);
							}else if (enumsComponentsType.compareTo(EnumsComponentsType.TextLabel) == 0) {
								//文本框组
								basePanel = getTextFieldComponentItem(componentsSimpleInfo.getName(), componentsSimpleInfo.getLabel(),this.thisComponentsInfo,subBoxBasePanel);
							}else if (enumsComponentsType.compareTo(EnumsComponentsType.ButtonNormal) == 0) {
								//普通按钮
								basePanel = getNormalButtonFieldComponent(componentsSimpleInfo.getName(), componentsSimpleInfo.getLabel(),this.thisComponentsInfo,subBoxBasePanel);
							}else {
								LogUtils.error(this.thisComponentsInfo,"不支持的自定义组件", this.getClass());
								continue;
							}
							
							this.addSubComponents(basePanel.thisComponentsInfo,true);
						}else {
							//占位置
							this.addSubComponents(new BasePanel(IdGenUtils.uuid(),this.thisComponentsInfo,subBoxBasePanel,true) {
							}.thisComponentsInfo,true);
						}
					}
				}
				
			}
			
		};
		
		this.addSubComponents(itemPanel.thisComponentsInfo,true);
	}
	
	/**
	 * 添加输入框
	 * @param name 查询字段名
	 * @param labelName label显示字符串
	 */
	protected void addTextFieldComponent(String name,String labelName) {
		
		BasePanel basePanel = getTextFieldComponentItem(name, labelName,thisComponentsInfo,subBoxBasePanel);
		addSubComponents(basePanel.thisComponentsInfo,true);
	}
	
	/**
	 * 添加输入框
	 * @param name 查询字段名
	 * @param labelName label显示字符串
	 */
	protected void addTableComponent(String name,JTable jTable) {
		
		BaseTablePanel baseTablePanel = getTableComponentItem(name, jTable,thisComponentsInfo,subBoxBasePanel);
		addSubComponents(baseTablePanel.thisComponentsInfo,true);
	}

	/**
	 * 文件按钮
	 * @param name
	 * @param labelName
	 */
	protected void addFileButtonFieldComponent(String name,String labelName) {

		BasePanel basePanel = getFileButtonFieldComponent(name, labelName,thisComponentsInfo,subBoxBasePanel);
		addSubComponents(basePanel.thisComponentsInfo,true);
	}

	/**
	 * 添加按钮
	 * @param name 查询字段名
	 * @param labelName label显示字符串
	 */
	protected void addNormalButtonFieldComponent(String name,String labelName) {
		
		BasePanel basePanel = getNormalButtonFieldComponent(name, labelName,thisComponentsInfo,subBoxBasePanel);
		addSubComponents(basePanel.thisComponentsInfo,true);
	}
	
	/**
	 * 添加输入框
	 * @param name 查询字段名
	 * @param labelName label显示字符串
	 * @param replaceValue 替换内容
	 */
	private BasePanel getTextFieldComponentItem(String name,String labelName,ComponentsInfo parent,ComponentsInfo box) {
		
		BasePanel itemPanel = new BasePanel(name,parent,box,true) {

			@Override
			protected void init() {
				this.width = 200;
				this.height = 40;
				super.init();
				this.jPanel.setLayout(new BorderLayout());
				//this.jPanel.setPreferredSize(new Dimension(width, height));
			}
			
			@Override
			protected void addCompont() {
				
				JLabel bl1=new JLabel(labelName);
				bl1.setFont(new Font("宋体",Font.BOLD,15));
				bl1.setForeground(Color.blue);
				//bl1.setPreferredSize(new Dimension(100, 25));
				setComponent(new ComponentsInfo(name, labelName, EnumsComponentsType.Label,bl1));
				jPanel.add(bl1,BorderLayout.WEST);
				
				CommonTextField commonTextField = new CommonTextField();
				//commonTextField.setReplaceValue(replaceValue);
				JTextField tField = commonTextField.gettField();
				tField.setEditable(true);
				
				jPanel.add(tField,BorderLayout.EAST);
				setComponent(new ComponentsInfo(name, labelName, EnumsComponentsType.Text,tField));
				jPanel.repaint();
			}
		};
		
		return itemPanel;
		
	}
	
	/**
	 * 添加表格
	 * @param name 组件名
	 * @param tableData 表格数据
	 */
	private BaseTablePanel getTableComponentItem(String name,JTable jTable,ComponentsInfo parent,ComponentsInfo box) {
		
		BaseTablePanel itemPanel = new BaseTablePanel(name,parent,box,true) {
			
			@Override
			protected JTable getDataTable(Map<String, Object> parameters) {
				//jTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
				return jTable;
			}
			
		};
		
		//构建一下panel，不然会无限构建
		itemPanel.getPanel();
		
		return itemPanel;
		
	}
	
	/**
	 * 添加按钮
	 * @param name 查询字段名
	 * @param labelName label显示字符串
	 */
	private BasePanel getFileButtonFieldComponent(String name,String labelName,ComponentsInfo parent,ComponentsInfo box) {
		
		BasePanel itemPanel = new BasePanel(name,parent,box,true) {
			
			@Override
			protected void init() {
				this.width = 150;
				this.height = 40;
				super.init();
				this.jPanel.setLayout(new BorderLayout());
				//this.jPanel.setPreferredSize(new Dimension(this.width, this.height));
			}

			@Override
			protected void addCompont() {
				
				JLabel bl1=new JLabel(labelName);
				
				bl1.setFont(new Font("宋体",Font.BOLD,15));
				bl1.setForeground(Color.blue);
				//bl1.setPreferredSize(new Dimension(100, 25));
				setComponent(new ComponentsInfo(name, labelName, EnumsComponentsType.Label,bl1));
				this.jPanel.add(bl1,BorderLayout.WEST);
				
				JButton fileButton = JButtonUtils.getButton("文件", Color.LIGHT_GRAY);
				this.jPanel.add(fileButton,BorderLayout.EAST);
				setComponent(new ComponentsInfo(name, labelName, EnumsComponentsType.ButtonFile,fileButton));
				this.jPanel.repaint();
			}
			
		};
		
		return itemPanel;
		
	}
	
	/**
	 * 添加按钮
	 * @param name 查询字段名
	 * @param labelName label显示字符串
	 */
	private BasePanel getNormalButtonFieldComponent(String name,String labelName,ComponentsInfo parent,ComponentsInfo box) {
		
		BasePanel itemPanel = new BasePanel(name,parent,box,true) {
			
			@Override
			protected void addCompont() {
				
				JButton normButton = JButtonUtils.getButton(labelName, Color.LIGHT_GRAY);
				jPanel.add(normButton,BorderLayout.EAST);
				setComponent(new ComponentsInfo(name, labelName, EnumsComponentsType.ButtonNormal,normButton));
				jPanel.repaint();
			}

			@Override
			protected void buttonClick(String name, Object value) {
				super.buttonClick(name, value);
				parent.getBasePanel().buttonClick(name, value);
			}
		};
		
		return itemPanel;
		
	}
	
	
	
	/**
	 * 获取main
	 * @return
	 */
	public Main getMainPanel() {
		
		return Main.getMain();
	}
	
	/**
	 * panel中添加其他控件的方法
	 */
	protected void addCompont() {};

	/**
	 * 需要自定义重置大小，例如刷新面板里面的元素什么大小的
	 */
	protected void resize() {};
	/**
	 * 所有监听事件
	 */
	protected void addListener() {
		
		/**
		 * 按钮监听
		 */
		for(ComponentsInfo componentsInfo : componentsInfosMap.values()) {
			
			EnumsComponentsType enumsComponentsType = componentsInfo.getEnumsComponentsType();
			String name = componentsInfo.getName();
			
			if (componentsInfo.isBeRegisterListener()) {
				continue;
			}
			componentsInfo.setBeRegisterListener(true);
			
			if (enumsComponentsType.compareTo(EnumsComponentsType.ButtonFile) == 0 || enumsComponentsType.compareTo(EnumsComponentsType.ButtonNormal) == 0) {
				
				LogUtils.log(componentsInfo,"初始化按钮监听事件", this.getClass());
				
				JButton jButton = (JButton) componentsInfo.getComponent();
				jButton.addActionListener(new ActionListener() {
					@Override
					public void actionPerformed(ActionEvent e) {
						LogUtils.log(componentsInfo,"点击了按钮", this.getClass());
						Object value = "";
						
						if (enumsComponentsType.compareTo(EnumsComponentsType.ButtonFile) == 0) {
							
							//文件按钮
							JFileChooser fileChooser = new JFileChooser();
			                int returnValue = fileChooser.showOpenDialog(null); // 显示文件选择对话框
			                if (returnValue == JFileChooser.APPROVE_OPTION) {
			                    File selectedFile = fileChooser.getSelectedFile();
			                    value = selectedFile.getAbsolutePath();
								parameters.put(name, value);
			                }
			                
						}else if (enumsComponentsType.compareTo(EnumsComponentsType.ButtonNormal) == 0) {
							
							//普通按钮
							getComponent(getInstaceName(componentsInfo.getParent())).getBasePanel().buttonClick(name, value);
							
						}
						
					}
				});
				
			}
			
		}
		
	};
	
	private EnumsComponentsType getEnumsComponentsType(BasePanel basePanel) {
		
		if (basePanel instanceof BaseDetailPanel) {
			return EnumsComponentsType.BaseDetailPanel;
		}else if (basePanel instanceof BaseDetailPanel) {
			return EnumsComponentsType.BaseDialogPanel;
		}else if (basePanel instanceof BaseFormPanel) {
			return EnumsComponentsType.BaseFormPanel;
		}else if (basePanel instanceof BaseListPanel) {
			return EnumsComponentsType.BaseListPanel;
		}else if (basePanel instanceof BaseQueryPanel) {
			return EnumsComponentsType.BaseQueryPanel;
		}else if (basePanel instanceof BaseTablePanel) {
			return EnumsComponentsType.BaseTablePanel;
		}else if (basePanel instanceof BasePanel) {
			return EnumsComponentsType.BasePanel;
		}else{
			LogUtils.error(thisComponentsInfo,"getBasePanel 未匹配到", this.getClass());
			return null;
		}
		
	}
	
	/**
	 * 
	 * 刷新
	 * 
	 * @param parameters
	 * @return
	 */
	public JPanel reloadTableData(Map<String, Object> parameters) {
		return jPanel;
	}
	
	/**
	 * 刷新表单数据，根据id获取数据，对组件进行赋值
	 * @return
	 */
	public boolean refreshData(String id) {
		
		if (StringUtils.isBlank(id)) {//为空
			return true;
		}
		
		setParamenters("id", id);
		
		Map<String, Object> currentData = getData(id);
		if (currentData != null) {
			parameters.putAll(currentData);
		}

		refreshData(parameters);
		
		return true;
	}

	/**
	 * 
	 * 刷新表单数据，对组件进行赋值
	 * 
	 * @param parameters
	 * @return
	 */
	public JPanel refreshData() {
		
		refreshData(parameters);
		
		return jPanel;
	};
	
	/**
	 * 
	 * 刷新表单数据，对组件进行赋值
	 * 
	 * @param parameters
	 * @return
	 */
	public JPanel refreshData(Map<String, Object> parameters) {
		
		if (parameters == null) {
			return jPanel;
		}
		
		for(ComponentsInfo componentsInfo : componentsInfosMap.values()) {
			
			String name = componentsInfo.getName();
			EnumsComponentsType enumsComponentsType = componentsInfo.getEnumsComponentsType();
			if (enumsComponentsType.compareTo(EnumsComponentsType.Text) == 0) {
				//文本组件
				Object value = parameters.get(name);

				JTextField tf = (JTextField) componentsInfo.getComponent();
				tf.setText(value == null ?"":value.toString());
			}
		}
		
		return jPanel;
	};
	

	/**
	 * 清空输入
	 */
	public void clearForm() {
		
		for(ComponentsInfo componentsInfo : componentsInfosMap.values()) {
			
			EnumsComponentsType enumsComponentsType = componentsInfo.getEnumsComponentsType();
			if (enumsComponentsType.compareTo(EnumsComponentsType.Text) == 0) {

				JTextField tf = (JTextField) componentsInfo.getComponent();
				tf.setText("");
			}
			resetParamenters();
		}
	}
	
	/**
	 * 重置请求参数
	 */
	public void resetParamenters() {
		
		parameters = new HashMap<String,Object>();
		
	}
	/**
	 * 设置请求参数
	 * @param name
	 * @param value
	 */
	public void setParamenters(String name,Object value) {
		
		parameters.put(name, value);
		
	}

	/**
	 * 获取请求参数
	 * @param name
	 */
	public String getParamenters(String name) {
		
		if (parameters.containsKey(name)) {
			return parameters.get(name).toString();
		}else {
			return "";
		}
	}
	
	/**
	 * 获取请求参数
	 * @param name
	 */
	public String getParamenters(String name,Map<String, Object> parameters) {
		
		if (parameters != null && parameters.containsKey(name)) {
			return parameters.get(name).toString();
		}else {
			return "";
		}
	}
	
	public void refreshParameters() {
		
		for(ComponentsInfo componentsInfo : componentsInfosMap.values()) {
			
			EnumsComponentsType enumsComponentsType = componentsInfo.getEnumsComponentsType();
			String name = componentsInfo.getName();
			
			if (enumsComponentsType.compareTo(EnumsComponentsType.Text) == 0) {

				JTextField tf = (JTextField) componentsInfo.getComponent();
				String valueString = tf.getText();
				
				parameters.put(name, valueString);
			}
		}

	}
	
	/***
	 * 
	 * >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>需要重写
	 * 
	 * 
	 */
	/**
	 * 
	 * @param id
	 * @return
	 */
	protected Map<String, Object> getData(String id) {
		return null;
	}

	/**
	 * 
	 * 按钮点击事件
	 * @param name 按钮名称
	 * @param value 附带值
	 */
	protected void buttonClick(String name,Object value) {
		
	}
	
	public static String getInstaceName(ComponentsInfo thisComponentsInfo) {
		
		ComponentsInfo box = thisComponentsInfo.getBoxComponentsInfo();
		
		String instanceName = "["+thisComponentsInfo.getName()+"<"+thisComponentsInfo.getEnumsComponentsType().type+">]";
		//找到顶层的的盒子
		ComponentsInfo root = Main.getMain().rootComponentsInfo;
		while (!StringUtils.equals(box.getUuid(), root.getUuid())) {
			instanceName = box.getName()+"."+instanceName;
			box = box.getBoxComponentsInfo();
		}
		instanceName = root.getName()+"."+instanceName;
		
		return instanceName;
	};
}
