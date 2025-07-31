package com.tb.pro.main.common;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JTable;

import com.tb.pro.main.common.enums.EnumsComponentsType;
import com.tb.pro.main.entity.ComponentsInfo;
import com.tb.pro.utils.LogUtils;

public abstract class BaseTablePanel extends BasePanel{
	
	public BaseTablePanel(String instanceName, ComponentsInfo parent, ComponentsInfo box, Boolean followBox) {
		super(instanceName, parent, box, followBox);
	}
	//右键点击显示的按钮，1-详情，2-修改，3-删除
	private List<String> showButtons;

	@Override
	protected void init() {
		width = parent.getBasePanel().width;
		height = 400;
		super.init();
		//jPanel.setPreferredSize(new Dimension(width, height));
		jPanel.setLayout(new FlowLayout(FlowLayout.CENTER));

		showButtons = new ArrayList<>();
		showButtons.add("1");
		showButtons.add("2");
		showButtons.add("3");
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
	 * 删除数据
	 * @return
	 * @throws SQLException 
	 */
	protected boolean deleteData(String id) {return false;};
	/**
	 * 监听修改按钮点击事件
	 * @throws SQLException 
	 */
	protected ComponentsInfo updateButtonClick(String id) {return null;};
	
	/**
	 * 监听详情按钮点击事件
	 * @throws SQLException 
	 */
	protected ComponentsInfo detailButtonClick(String id) {return null;};
	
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
		ComponentsInfo componentsInfo = getComponent("jTable", EnumsComponentsType.Table);
		if (componentsInfo != null) {
			//重置为新的pannel
			componentsInfo.setThisObject(jTable);
			//新的table，需要重新设置监听
			addListener();
		}else {
			addSubComponents(new ComponentsInfo("jTable", "jTable", EnumsComponentsType.Table, jTable),false);
		}
		
		ComponentsInfo jScrollPaneComponentsInfo = getComponent("jScrollPane", EnumsComponentsType.scrollpanel);
		JScrollPane jScrollPane = new JScrollPane();
		if (jScrollPaneComponentsInfo != null) {
			jScrollPane = (JScrollPane) jScrollPaneComponentsInfo.getComponent();
		}else {
			addSubComponents(new ComponentsInfo("jScrollPane", "jScrollPane", EnumsComponentsType.scrollpanel, jScrollPane),false);
			jPanel.add(jScrollPane);
		}
		
		jScrollPane.setViewportView(jTable);
		jScrollPane.repaint();
	}
	
	@Override
	protected void addListener() {
		
		ComponentsInfo componentsInfo = getComponent("jTable",EnumsComponentsType.Table);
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

		            JMenuItem detailMenItem = new JMenuItem();
		            detailMenItem.setText("  详情  ");
		            detailMenItem.addActionListener(new ActionListener() {
		                public void actionPerformed(ActionEvent evt) {
		                    Object id = jTable.getValueAt(focusedRowIndex, 0);
		                    try {
		                    	
		                    	detailButtonClick(id==null?"":id.toString());
		                    	
		                    }catch (Exception e) {
		                    	LogUtils.error(thisComponentsInfo,"详情操作失败", this.getClass(),e);
							}
		                }
		            });
		            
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
		            JMenuItem updateMenItem = new JMenuItem();
		            updateMenItem.setText("  修改  ");
		            updateMenItem.addActionListener(new ActionListener() {
		                public void actionPerformed(ActionEvent evt) {
		                    Object id = jTable.getValueAt(focusedRowIndex, 0);
		                    try {
		                    	
		                    	updateButtonClick(id==null?"":id.toString());
		                    	
		                    }catch (Exception e) {
		                    	LogUtils.error(thisComponentsInfo,"修改操作失败", this.getClass(),e);
								showMessage("catch error "+e.getLocalizedMessage());
							}
		                }
		            });
		            
		            if (showButtons.contains("1")) {
			            jpopupMenu.add(detailMenItem);
					}
		            if (showButtons.contains("2")) {
			            jpopupMenu.add(updateMenItem);
					}
		            if (showButtons.contains("3")) {
			            jpopupMenu.add(delMenItem);
					}
		            if (!showButtons.isEmpty()) {
			            jpopupMenu.show(jTable, event.getX(), event.getY());
					}
		            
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
	public List<String> getShowButtons() {
		return showButtons;
	}
	public void setShowButtons(List<String> showButtons) {
		if (showButtons == null) {
			showButtons = new ArrayList<>();
		}
		this.showButtons = showButtons;
	}
	
	
}
