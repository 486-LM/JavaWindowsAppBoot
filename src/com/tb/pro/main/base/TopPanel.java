package com.tb.pro.main.base;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;

import com.tb.pro.Main;
import com.tb.pro.main.common.BasePanel;
import com.tb.pro.utils.JButtonUtils;

/**
 * 顶部菜单窗口
 * @author tb
 *
 */
public class TopPanel extends BasePanel{
	
	
	public TopPanel(JFrame parent) {
		super(parent);
		// TODO Auto-generated constructor stub
	}

	protected void init() {
		
		setBorder();
		
	}
	
	protected void addCompont() {
		
		JButton fileButton = JButtonUtils.getButton("文件", Color.LIGHT_GRAY);
		this.jPanel.add(fileButton);
		setComponent("fileButton", fileButton);
		
		JButton logButton = JButtonUtils.getButton("日志", Color.LIGHT_GRAY);
		this.jPanel.add(logButton);
		setComponent("logButton", logButton);
	}

	@Override
	protected void addListener() {
		
		JButton jButton = (JButton) getComponent("fileButton");
		
		jButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				JFileChooser fileChooser = new JFileChooser();
                int returnValue = fileChooser.showOpenDialog(null); // 显示文件选择对话框
                if (returnValue == JFileChooser.APPROVE_OPTION) {
                    File selectedFile = fileChooser.getSelectedFile();
                    showMessage("Selected file: " + selectedFile.getAbsolutePath());
                }
			}
		});
		
		JButton logButton = (JButton) getComponent("logButton");
		
		logButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				Main.logInfoPanel.jDialog.setVisible(true);
			}
		});
	}
}
