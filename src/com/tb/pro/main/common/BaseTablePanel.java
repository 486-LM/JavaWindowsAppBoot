package com.tb.pro.main.common;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.Border;

import com.tb.pro.utils.LogUtils;

public abstract class BaseTablePanel extends BasePanel{
	
	private List<String> queryComponentNames = new ArrayList<String>(); //查询文本控件名
	
	//右键点击显示的按钮，1-详情，2-修改，3-删除
	private List<String> showButtons = new ArrayList<>();
	
	/**
	 * @param parent panel的父级窗口对象
	 * @param x panel位置的起点x坐标
	 * @param y panel位置的起点y坐标
	 * @param width  panel的宽
	 * @param height panel的高
	 */
	public BaseTablePanel(Object parent,int x,int y, int width, int height) {
		
		super(parent, x, y, width, height);
		
	}
	/**
	 * @param parent panel的父级窗口对象
	 * @param width  panel的宽
	 * @param height panel的高
	 */
	public BaseTablePanel(Object parent) {
		
		super(parent);
		
	}

	public JPanel getPanel() {
		
		
		if (this.jPanel != null) {
			return jPanel;
		}
		showButtons.add("1");
		showButtons.add("2");
		showButtons.add("3");
		
		BasePanel parentPanel = (BasePanel)parent;

		this.width = parentPanel.jPanel.getWidth();
		//默认的初始化
		JPanel panel = new JPanel();
		panel.setVisible(true);
		panel.setSize(width, 400);
		//panel.setLayout(new FlowLayout(FlowLayout.CENTER));
		panel.setLayout(new BorderLayout());
		Border border = BorderFactory.createEtchedBorder();
		panel.setBorder(border);
		//panel.setBackground(Color.red);

		jPanel = panel;
		
		init();
		addCompont();
		addListener();
		
		tAddComponent();
		tTableListener();
		/*if (UserUtils.isAdmin()) {
		}*/

		return jPanel;
	};
	/**
	 * 重新加载table数据
	 */
	@Override
	public JPanel reloadData() {

		JTable jTable = getDataTable();
		if (jTable == null) {
			LogUtils.error("未获取到数据表格pannel实例", this.getClass());
		}

		//jTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF); // 关闭自动调整
		//jTable.setPreferredScrollableViewportSize(new Dimension(jPanel.getWidth(), jPanel.getHeight())); 
		setComponent("jTable", jTable);
		
		JScrollPane jScrollPane = (JScrollPane)getComponent("jScrollPane");
		jScrollPane.setViewportView(jTable);
		jScrollPane.repaint();
		
		tTableListener();//由于table已经是新的对象了，所以这里重新声明监听事件
		
		return jPanel;
	}
	
	/**
	 * 添加右键点击菜单
	 * @param name 查询字段名
	 * @param labelName label显示字符串
	 */
	protected void addClickMenuComponent(String name,String labelName) {
		
		JLabel bl1=new JLabel(labelName);
		
		bl1.setFont(new Font("宋体",Font.BOLD,20));
		bl1.setForeground(Color.blue);
		setComponent(name+"Label", bl1);
		
		jPanel.add(bl1);
		
		final TextField tField = new TextField("",5);
		jPanel.add(tField);
		setComponent(name+"TextField", tField);
		queryComponentNames.add(name);
	}
	
	/**
	 * 获取数据表格
	 * @return
	 */
	protected abstract JTable getDataTable();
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
	protected BasePanel updateButtonClick(String id,BasePanel updateFormPanel) {return null;};
	
	/**
	 * 监听详情按钮点击事件
	 * @throws SQLException 
	 */
	protected BasePanel detailButtonClick(String id,BasePanel detailPanel) {return null;};
	
	
	private void tAddComponent() {
		
		JTable jTable = null;
		try {
			jTable = getDataTable();
		} catch (Exception e) {
			LogUtils.error("表格组件创建失败", this.getClass(),e);
			return;
		}
		if (jTable == null) {
			LogUtils.error("表格组件创建失败", this.getClass());
			return;
		}

		int tableHeight = jTable.getHeight();
		if (tableHeight <= 10) {
			tableHeight = 200;
		}
		//jTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF); // 关闭自动调整
		jTable.setPreferredScrollableViewportSize(new Dimension(width-30,tableHeight)); 
		setComponent("jTable", jTable);
		JScrollPane jScrollPane = new JScrollPane(jTable); 
		jScrollPane.setViewportView(jTable);
		setComponent("jScrollPane", jScrollPane);

		jPanel.add(jScrollPane,BorderLayout.CENTER);
		
	}
	
	public JScrollPane getJScrollPane() {
		return (JScrollPane) getComponent("jScrollPane");
	}
	
	private void tTableListener() {
		
		JTable jTable = (JTable) getComponent("jTable");
		if (jTable == null) {
			return;
		}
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
		                    BasePanel detailPanel = (BasePanel)getListPanel().getComponent("detailPanel");
		                    try {
		                    	
		                    	detailPanel = detailButtonClick(id==null?"":id.toString(),detailPanel);
		                    	getListPanel().setComponent("detailPanel", detailPanel);
		                    }catch (Exception e) {
		                    	LogUtils.error("详情操作失败", this.getClass(),e);
								showMessage("catch error "+e.getLocalizedMessage());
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
									reloadData();
								}
			                    
							}
		                }
		            });
		            JMenuItem updateMenItem = new JMenuItem();
		            updateMenItem.setText("  修改  ");
		            updateMenItem.addActionListener(new ActionListener() {
		                public void actionPerformed(ActionEvent evt) {
		                    Object id = jTable.getValueAt(focusedRowIndex, 0);
		                    BasePanel updateFormPanel = (BasePanel) getComponent("updateFormPanel");
		                    try {
		                    	
		                    	updateFormPanel = updateButtonClick(id==null?"":id.toString(),updateFormPanel);
		                    	setComponent("updateFormPanel", updateFormPanel);
		                    }catch (Exception e) {
		                    	LogUtils.error("修改操作失败", this.getClass(),e);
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
