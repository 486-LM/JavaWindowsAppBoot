package com.tb.pro.main.common;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;

import javax.swing.BoxLayout;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import org.apache.log4j.Logger;

import com.tb.pro.main.common.enums.EnumsComponentsType;
import com.tb.pro.main.entity.ComponentsInfo;

public class BaseDialog {
	
	private Logger logger = Logger.getLogger(BaseDialog.class);

	private BasePanel bPanel;
	private JDialog jDialogComponent;
	private JScrollPane jScrollPane;
	
	/**
	 * 弹窗信息
	 * @param message
	 */
	public static void showMessage(String message) {
		JOptionPane.showMessageDialog(null, message);
	}
	
	/**
	 * 弹窗信息
	 * @param message
	 */
	public BaseDialog dialogOpen(String name,int width,int height,ComponentsInfo bp) {
		
		dialogOpen(name, width, height, bp, false);
		
		return this;
	}
	
	/**
	 * 弹窗信息
	 * @param message
	 */
	public BaseDialog dialogOpen(String name,int width,int height,ComponentsInfo bp,boolean resizable) {
		
		dialogOpen(name, width, height, bp, resizable,true);
		return this;
	}
	
	/**
	 * 弹窗
	 * @param name 名称
	 * @param width 宽
	 * @param height 高
	 * @param bp 弹窗内容面板
	 * @param resizable 是否可以修改大小
	 * @param modal 是否前置
	 * @return
	 */
	public BaseDialog dialogOpen(String name,int width,int height,ComponentsInfo bp,boolean resizable,boolean modal) {
		
		bPanel = bp.getBasePanel();
		JPanel bJPanel = bPanel.getPanel();
		//bJPanel.setPreferredSize(new Dimension(width-50, height-50));
		
		//子元素
		List<ComponentsInfo> componentsInfos = bp.getSubCompoentsInfoList();
		/*if (componentsInfos != null && !componentsInfos.isEmpty()) {
			for (ComponentsInfo componentsInfo : componentsInfos) {
				if (componentsInfo.getEnumsComponentsType().compareTo(EnumsComponentsType.BaseTablePanel) == 0) {
					//表格，重置表格大小
					JPanel tablePanel = componentsInfo.getBasePanel().getPanel();
					tablePanel.setPreferredSize(new Dimension(width-50, 400));
					tablePanel.setLayout(new BoxLayout(tablePanel, BoxLayout.PAGE_AXIS));
				}
			}
		}
		*/
		bJPanel.setLayout(new BoxLayout(bJPanel, BoxLayout.Y_AXIS));
		//默认的初始化
		jScrollPane = new JScrollPane(bJPanel);
		
		jDialogComponent = new JDialog(new JFrame(),name, modal);
		jDialogComponent.setName(name);
		jDialogComponent.setSize(new Dimension(width+50, height));
		jDialogComponent.setLocationRelativeTo(null);
		//jDialogComponent.setLayout(new BorderLayout());
		jDialogComponent.add(jScrollPane);
		jDialogComponent.addWindowListener(new WindowAdapter() {
			
			@Override
			public void windowClosing(WindowEvent e) {
				// TODO Auto-generated method stub
				dialogClosing();
			}
			
		});;
		jDialogComponent.setResizable(resizable);
		jDialogComponent.setVisible(true);
		jDialogComponent.validate();
		jDialogComponent.repaint();
		
		return this;
	}
	
	public void dialogShow() {
		this.jDialogComponent.setVisible(true);
	}
	
	public void dialogDispose() {
		this.jDialogComponent.dispose();
	}
	
	public void dialogRepaint() {
		this.jDialogComponent.revalidate();
		this.jDialogComponent.repaint();
	}
	
	protected void dialogClosing() {
		//logger.info("点击了关闭");
	}
}
