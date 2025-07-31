package com.tb.pro.main.sys;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.Border;

import com.tb.pro.main.common.BasePanel;
import com.tb.pro.main.entity.ComponentsInfo;

/**
 * 首页视图
 * @author tb
 *
 */
public class MainViewPanel extends BasePanel{

	public MainViewPanel(String instanceName, ComponentsInfo parent, ComponentsInfo box, Boolean followBox) {
		super(instanceName, parent, box, followBox);
	}

	@Override
	protected void init() {
		
		jPanel.setLayout(new BorderLayout());
		
	}

	@Override
	protected void addCompont() {
		
		JLabel bl1=new JLabel("首页");
		
		bl1.setFont(new Font("宋体",Font.BOLD,15));
		bl1.setForeground(Color.gray);
		//bl1.setPreferredSize(new Dimension(100, 25));
		Border border = BorderFactory.createEtchedBorder();
		bl1.setBorder(border);
		bl1.setHorizontalAlignment(SwingConstants.CENTER);
		
		jPanel.add(bl1,BorderLayout.CENTER);
		
	}

}
