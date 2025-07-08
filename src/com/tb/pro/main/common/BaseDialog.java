package com.tb.pro.main.common;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.BoxLayout;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import org.apache.log4j.Logger;

public class BaseDialog {
	
	private Logger logger = Logger.getLogger(BaseDialog.class);

	public JDialog jDialog;
	public BasePanel bp;

	/**
	 * 弹窗信息
	 * @param message
	 */
	public void showMessage(String message) {
		JOptionPane.showMessageDialog(null, message);
	}
	
	/**
	 * 弹窗信息
	 * @param message
	 */
	public BaseDialog dialogOpen(String name,int width,int height,BasePanel bp) {
		
		dialogOpen(name, width, height, bp, true);
		
		return this;
	}
	
	/**
	 * 弹窗信息
	 * @param message
	 */
	public BaseDialog dialogOpen(String name,int width,int height,BasePanel bp,boolean resizable) {
		
		dialogOpen(name, width, height, bp, resizable,true);
		return this;
	}
	
	/**
	 * 弹窗信息
	 * @param message
	 */
	public BaseDialog dialogOpen(String name,int width,int height,BasePanel bp,boolean resizable,boolean modal) {
		
		BasePanel containerPannel = new BasePanel(this) {
			
			@Override
			protected void addCompont() {
				
			}
		};
		JPanel coJPanel = containerPannel.getPanel();
		coJPanel.setLayout ( new  BoxLayout (coJPanel, BoxLayout.Y_AXIS));
		coJPanel.add(bp.getPanel());
		coJPanel.setPreferredSize(new Dimension(bp.getPanel().getWidth()-30,bp.getPanel().getHeight()));
		JScrollPane jScrollPane = new JScrollPane(coJPanel);
		
		this.bp = bp;
		
		jDialog = new JDialog(new JFrame(),name, modal);
		
		jDialog.setName(name);
		jDialog.setSize(width, height);
		jDialog.setLocationRelativeTo(null);
		jDialog.setLayout(new BorderLayout());
		jDialog.add(jScrollPane,BorderLayout.CENTER);
		jDialog.addWindowListener(new WindowAdapter() {
			
			@Override
			public void windowClosing(WindowEvent e) {
				// TODO Auto-generated method stub
				dialogClosing();
			}
			
		});;
		((BasePanel)bp.parent).setComponent("dialog", jDialog);
		jDialog.setResizable(resizable);
		jDialog.setVisible(true);
		jDialog.repaint();
		return this;
	}
	
	protected void dialogClosing() {
		//logger.info("点击了关闭");
	}
}
