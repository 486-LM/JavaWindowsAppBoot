package com.tb.pro.main.entity;

import java.awt.Component;
import java.util.List;
import java.util.UUID;

import javax.swing.JPanel;

import org.apache.commons.lang3.StringUtils;

import com.google.common.collect.Lists;
import com.tb.pro.main.common.BasePanel;
import com.tb.pro.main.common.enums.EnumsComponentsType;
import com.tb.pro.utils.LogUtils;

/**
 * 组件信息
 * @author tangbin
 * @date 2025年7月9日
 */
public class ComponentsInfo {
	
	private String uuid = UUID.randomUUID().toString();

	private String name;
	
	private String labelName;
	
	/**
	 * 当前组件对象，basePanel/component
	 */
	private Object thisObject;
	/**
	 * 所属容器
	 */
	private ComponentsInfo boxComponentsInfo;
	/**
	 * 父级
	 */
	private ComponentsInfo parent;
	/**
	 * 包含的所有子容器
	 */
	private List<ComponentsInfo> subCompoentsInfoList;
	
	private EnumsComponentsType enumsComponentsType;
	
	/**
	 * 是否注册过监听了
	 */
	private boolean beRegisterListener;

	public ComponentsInfo(String name,String labelName,EnumsComponentsType enumsComponentsType,Object thisObject) {
		this.name = name;
		this.labelName = labelName;
		this.enumsComponentsType = enumsComponentsType;
		this.thisObject = thisObject;
	}
	
	public ComponentsInfo(String name,String labelName,EnumsComponentsType enumsComponentsType,ComponentsInfo parent,ComponentsInfo boxComponentsInfo,Object thisObject) {
		this.name = name;
		this.labelName = labelName;
		this.enumsComponentsType = enumsComponentsType;
		this.boxComponentsInfo = boxComponentsInfo;
		this.thisObject = thisObject;
		this.parent = parent;
	}
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLabelName() {
		return labelName;
	}

	public void setLabelName(String labelName) {
		this.labelName = labelName;
	}

	public EnumsComponentsType getEnumsComponentsType() {
		return enumsComponentsType;
	}

	public void setEnumsComponentsType(EnumsComponentsType enumsComponentsType) {
		this.enumsComponentsType = enumsComponentsType;
	}
	
	public ComponentsInfo getBoxComponentsInfo() {
		return boxComponentsInfo;
	}

	public void setBoxComponentsInfo(ComponentsInfo boxComponentsInfo) {
		this.boxComponentsInfo = boxComponentsInfo;
	}

	public Object getThisObject() {
		return thisObject;
	}

	public void setThisObject(Object thisObject) {
		this.thisObject = thisObject;
	}

	public List<ComponentsInfo> getSubCompoentsInfoList() {
		return subCompoentsInfoList;
	}

	public void addSubCompoentsInfoList(ComponentsInfo componentsInfo) {
		if (this.subCompoentsInfoList == null) {
			this.subCompoentsInfoList = Lists.newArrayList();
		}
		if (this.subCompoentsInfoList.stream().anyMatch(x->StringUtils.equals(x.getName(), componentsInfo.getName()))) {
			//已经存在了
			LogUtils.error(componentsInfo,"组件：【"+name+"】中已经存在【"+componentsInfo.getName()+"】的子组件了", this.getClass(),null);
			return;
		}
		this.subCompoentsInfoList.add(componentsInfo);
	}

	public BasePanel getBasePanel() {
		if (thisObject instanceof BasePanel) {
			return (BasePanel)thisObject;
		}
		return null;
	}

	public Component getComponent() {
		return (Component)thisObject;
	}

	public boolean isBeRegisterListener() {
		return beRegisterListener;
	}

	public void setBeRegisterListener(boolean beRegisterListener) {
		this.beRegisterListener = beRegisterListener;
	}

	public ComponentsInfo getParent() {
		return parent;
	}

	public void setParent(ComponentsInfo parent) {
		this.parent = parent;
	}

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}
	
}
