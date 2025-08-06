package com.tb.pro.main.common;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JTable;

import com.google.common.collect.Lists;
import com.tb.pro.common.enums.EnumsCommonTableMenu;
import com.tb.pro.main.common.enums.EnumsComponentsType;
import com.tb.pro.main.entity.ComponentsInfo;
import com.tb.pro.main.entity.TableMenuEntity;
import com.tb.pro.utils.LogUtils;

public abstract class BaseTablePanel extends BasePanel{
	
	public BaseTablePanel(String instanceName, ComponentsInfo parent, ComponentsInfo box, Boolean followBox) {
		super(instanceName, parent, box, followBox);
	}
	//右键点击显示的按钮，1-详情，2-修改，3-删除
	public List<TableMenuEntity> commonButtons;
	public List<TableMenuEntity> showButtons;

	@Override
	protected void init() {
		width = parent.getBasePanel().width;
		height = 400;
		showButtons = Lists.newArrayList();
		commonButtons = Lists.newArrayList(TableMenuEntity.init(EnumsCommonTableMenu.DETAIL),TableMenuEntity.init(EnumsCommonTableMenu.UPDATE),TableMenuEntity.init(EnumsCommonTableMenu.DELETE));
		super.init();
		//jPanel.setPreferredSize(new Dimension(width, height));
		jPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
	}
	
	/**
	 * 重新加载table数据
	 */
	@Override
	public JPanel reloadTableData(Map<String, Object> parameters) {

		JTable jTable = null;
		try {
			jTable = getDataTable(parameters);
		} catch (Exception e) {
			LogUtils.error(thisComponentsInfo,"表格组件创建失败", this.getClass(),e);
			return null;
		}

		rebuildTable(jTable);
		
		return jPanel;
	}
	
	/**
	 * 获取数据表格
	 * @return
	 */
	protected abstract JTable getDataTable(Map<String, Object> parameters);
	/**
	 * 监听菜单点击事件
	 * @throws SQLException 
	 */
	protected void menuClick(String code,List<Object> datas) {};
	
	@Override
	protected void addCompont() {
		
		JTable jTable = null;
		try {
			jTable = getDataTable(null);
		} catch (Exception e) {
			LogUtils.error(thisComponentsInfo,"表格组件创建失败", this.getClass(),e);
			return;
		}
		rebuildTable(jTable);
	}
	
	private void rebuildTable(JTable jTable) {
		
		if (jTable == null) {
			LogUtils.error(thisComponentsInfo,"表格组件创建失败", this.getClass(),null);
			return;
		}
		
		int tableHeight = jTable.getHeight();
		int tableWidth = jTable.getWidth();
		if (tableHeight <= 10) {
			tableHeight = 200;
		}
		
		//jTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF); // 关闭自动调整
		jTable.setPreferredScrollableViewportSize(new Dimension(width,height)); 
		ComponentsInfo componentsInfo = getComponent(instanceName+"_jTable", EnumsComponentsType.Table);
		if (componentsInfo != null) {
			//重置为新的pannel
			componentsInfo.setThisObject(jTable);
			//新的table，需要重新设置监听
			addListener();
		}else {
			addSubComponents(new ComponentsInfo(instanceName+"_jTable", "jTable", EnumsComponentsType.Table, jTable),false);
		}
		
		ComponentsInfo jScrollPaneComponentsInfo = getComponent(instanceName+"_jScrollPane", EnumsComponentsType.scrollpanel);
		JScrollPane jScrollPane = new JScrollPane();
		if (jScrollPaneComponentsInfo != null) {
			jScrollPane = (JScrollPane) jScrollPaneComponentsInfo.getComponent();
		}else {
			addSubComponents(new ComponentsInfo(instanceName+"_jScrollPane", "jScrollPane", EnumsComponentsType.scrollpanel, jScrollPane),false);
			jPanel.add(jScrollPane);
		}
		
		jScrollPane.setViewportView(jTable);
		jScrollPane.repaint();
	}
	
	@Override
	protected void addListener() {
		
		ComponentsInfo componentsInfo = getComponent(instanceName+"_jTable",EnumsComponentsType.Table);
		if (componentsInfo == null) {
			return;
		}
		JTable jTable = (JTable) componentsInfo.getComponent();
		jTable.addMouseListener(new MouseAdapter() {

			@Override
			public void mouseClicked(MouseEvent event) {
				
				if (event.getButton() == MouseEvent.BUTTON3) {//右键点击
					//通过点击位置找到点击为表格中的行
		            int focusedRowIndex = jTable.rowAtPoint(event.getPoint());
		            if (focusedRowIndex == -1) {
		                return;
		            }
		            //将表格所选项设为当前右键点击的行
		            jTable.setRowSelectionInterval(focusedRowIndex, focusedRowIndex);
		            //弹出菜单
		            JPopupMenu jpopupMenu = new JPopupMenu();
		            
		            if (showButtons != null && !showButtons.isEmpty()) {
						for (int i = 0; i < showButtons.size(); i++) {
							
							TableMenuEntity tableMenuEntity = showButtons.get(i);
							String name = tableMenuEntity.getName();
							String code = tableMenuEntity.getCode();
							List<Integer> dataIndexList  = tableMenuEntity.getDataIndexList();
							Boolean refreshTableData = tableMenuEntity.getRefreshTableData();
							
							//没注册过监听
							JMenuItem menuItem = new JMenuItem();
							menuItem.setText("  "+name+"  ");
							menuItem.addActionListener(new ActionListener() {
				                public void actionPerformed(ActionEvent evt) {
				                	
				                	List<Object> dataList = Lists.newArrayList();
				                	for (int j = 0; j < dataIndexList.size(); j++) {
					                    Object data = jTable.getValueAt(focusedRowIndex, j);
					                    dataList.add(data);
									}
				                    try {
				                    	
				                    	menuClick(code, dataList);
				                    	if (refreshTableData) {
				                    		reloadTableData(null);
										}
				                    	
				                    }catch (Exception e) {
				                    	LogUtils.error(thisComponentsInfo,"操作失败", this.getClass(),e);
									}
				                }
				            });

				            jpopupMenu.add(menuItem);
						}
						
			            if (!showButtons.isEmpty()) {
				            jpopupMenu.show(jTable, event.getX(), event.getY());
						}
					}
		            
		            /*
		            JMenuItem delMenItem = new JMenuItem();
		            delMenItem.setText("  删除  ");
		            delMenItem.addActionListener(new ActionListener() {
		                public void actionPerformed(ActionEvent evt) {
		                	
		                	int c = JOptionPane.showConfirmDialog(null, "确定删除吗？");
		                	if (c == JOptionPane.OK_OPTION) {

			                    Object id = jTable.getValueAt(focusedRowIndex, 0);
			                    if (deleteData(id.toString())) {
			                    	reloadTableData(null);
								}
			                    
							}
		                }
		            });
		            */
		            
		            
				} else {
					
					//通过点击位置找到点击为表格中的行
		            int focusedRowIndex = jTable.rowAtPoint(event.getPoint());
		            if (focusedRowIndex == -1) {
		                return;
		            }
		            //将表格所选项设为当前右键点击的行
		            jTable.setRowSelectionInterval(focusedRowIndex, focusedRowIndex);
					
					
				}
				
			}
			
		});
		
	}
	
}
