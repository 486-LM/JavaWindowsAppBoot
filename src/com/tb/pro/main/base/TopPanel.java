package com.tb.pro.main.base;

import java.awt.Color;

import javax.swing.JButton;

import org.apache.commons.lang3.StringUtils;

import com.tb.pro.main.common.BasePanel;
import com.tb.pro.main.common.enums.EnumsComponentsType;
import com.tb.pro.main.entity.ComponentsInfo;
import com.tb.pro.utils.JButtonUtils;

/**
 * 顶部菜单窗口
 * @author tb
 *
 */
public class TopPanel extends BasePanel{
	
	public TopPanel(String instanceName, ComponentsInfo parent, ComponentsInfo box, boolean followBox) {
		super(instanceName, parent, box, followBox);
		// TODO Auto-generated constructor stub
	}


	protected void addCompont() {
		
		JButton fileButton = JButtonUtils.getButton("文件", Color.LIGHT_GRAY);
		addSubComponents(new ComponentsInfo("optionFileButton", "optionFileButton", EnumsComponentsType.ButtonFile,thisComponentsInfo,thisComponentsInfo, fileButton),true);
		
		JButton logButton = JButtonUtils.getButton("日志", Color.LIGHT_GRAY);
		addSubComponents(new ComponentsInfo("optionLogButton", "optionLogButton", EnumsComponentsType.ButtonNormal,thisComponentsInfo,thisComponentsInfo, logButton),true);
	}

	
	@Override
	protected void buttonClick(String name, Object value) {
		
		if (StringUtils.equals(name, "optionFileButton")) {
			showMessage("Selected file: " + value.toString());
		}else if (StringUtils.equals(name, "optionLogButton")) {
			getMainPanel().logInfoPanel.dialogShow();
		}
		super.buttonClick(name, value);
	}

}
