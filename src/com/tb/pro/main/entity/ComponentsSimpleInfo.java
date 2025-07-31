package com.tb.pro.main.entity;

import com.tb.pro.main.common.enums.EnumsComponentsType;

public class ComponentsSimpleInfo {

	private String name;
	
	private String label;
	
	private EnumsComponentsType enumsComponentsType;
	
	public static ComponentsSimpleInfo init(String name,String label,EnumsComponentsType enumsComponentsType) {
		ComponentsSimpleInfo componentsSimpleInfo = new ComponentsSimpleInfo();
		componentsSimpleInfo.setName(name);
		componentsSimpleInfo.setLabel(label);
		componentsSimpleInfo.setEnumsComponentsType(enumsComponentsType);
		return componentsSimpleInfo;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public EnumsComponentsType getEnumsComponentsType() {
		return enumsComponentsType;
	}

	public void setEnumsComponentsType(EnumsComponentsType enumsComponentsType) {
		this.enumsComponentsType = enumsComponentsType;
	}

	
	
}
