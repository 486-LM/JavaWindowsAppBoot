package com.tb.pro.main.sys;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Rectangle;

import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JScrollPane;

import com.tb.pro.main.common.BaseFormPanel;
import com.tb.pro.main.common.BasePanel;

/**
 * 登录表单
 * @author tb
 *
 */
public class LogInfoPanel extends BaseFormPanel{
	
	private BasePanel containerPannel;
	public JScrollPane jScrollPane;
	
	public LogInfoPanel(Object parent) {
		super(parent);
		containerPannel = new BasePanel(this) {
			
			@Override
			protected void addCompont() {
				
			}
		};
		containerPannel.getPanel().setLayout ( new  BoxLayout (containerPannel.getPanel(), BoxLayout.Y_AXIS));
		jScrollPane = new JScrollPane(containerPannel.getPanel());
	}
	
	@Override
	protected void init() {
	}
	
	@Override
	protected void addCompont() {
		
	}
	
	@Override
	public void tAddComponent() {
		
	}
	
	@Override
	public void tAddListener() {
		
	}

	public void addLog(String msg,Color color) {
		
		if (bp != null) {

			//containerPannel.getPanel().setVisible(false);
			JLabel bl1=new JLabel(msg);
			bl1.setFont(new Font("宋体",Font.BOLD,15));
			bl1.setForeground(color);
			//bl1.setPreferredSize(new Dimension(100, 25));
			containerPannel.getPanel().add(bl1,BorderLayout.WEST);
			//containerPannel.getPanel().setVisible(true);

			jScrollPane.setViewportView(containerPannel.getPanel());
			jScrollPane.repaint();
			
			bp.getPanel().add(jScrollPane);
			bp.getPanel().repaint();
			jDialog.repaint();
		}
		
	}
	
	public void dialog() {
		LogInfoPanel containerPannel = new LogInfoPanel(this);
		dialogOpen("文件数据库信息", 480, 750, containerPannel,true,false);
	}
	
	@Override
	protected void dialogClosing() {
		
		//showMessage("点击了关闭");
		//System.exit(0);
	}
}
