package com.tb.pro.main.entity;

import java.util.List;

import com.google.common.collect.Lists;
import com.tb.pro.common.enums.EnumsCommonTableMenu;

/**
 * 表格菜单
 * @author tangbin
 * @date 2025年8月5日
 */
public class TableMenuEntity {

	/**
	 * 菜单名称
	 */
	private String name;
	/**
	 * 菜单编码
	 */
	private String code;
	/**
	 * 操作完成后是否刷新表格数据
	 */
	private Boolean refreshTableData;
	/**
	 * 是否已经注册过监听了
	 */
	private Boolean registedListener;
	/**
	 * 点击回调需要获取的数据的索引，默认获取索引为0的数据
	 */
	private List<Integer> dataIndexList = Lists.newArrayList(0);
	
	public TableMenuEntity(String code,String name,Boolean refreshTableData) {
		this.code = code;
		this.name = name;
		this.refreshTableData = refreshTableData;
	}
	
	public static TableMenuEntity init(String code,String name,Boolean refreshTableData) {
		return new TableMenuEntity(code, name,refreshTableData);
	}
	
	public static TableMenuEntity init(String code,String name,Boolean refreshTableData,List<Integer> dataIndexList) {
		TableMenuEntity tableMenuEntity = new TableMenuEntity(code, name,refreshTableData);
		tableMenuEntity.setDataIndexList(dataIndexList);
		return tableMenuEntity;
	}
	
	public static TableMenuEntity init(EnumsCommonTableMenu enumsCommonTableMenu) {
		return new TableMenuEntity(enumsCommonTableMenu.code, enumsCommonTableMenu.name,enumsCommonTableMenu.refreshTableData);
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}

	public Boolean getRefreshTableData() {
		return refreshTableData;
	}

	public void setRefreshTableData(Boolean refreshTableData) {
		this.refreshTableData = refreshTableData;
	}

	public Boolean getRegistedListener() {
		return registedListener;
	}

	public void setRegistedListener(Boolean registedListener) {
		this.registedListener = registedListener;
	}

	public List<Integer> getDataIndexList() {
		return dataIndexList;
	}

	public void setDataIndexList(List<Integer> dataIndexList) {
		this.dataIndexList = dataIndexList;
	}
	
	
}
