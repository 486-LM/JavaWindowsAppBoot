package com.tb.pro.common.enums;

/**
 * 通用表格菜单
 * @author tangbin
 * @date 2025年8月5日
 */
public enum EnumsCommonTableMenu {
	DETAIL("commom_detail","详情",false),
	UPDATE("commom_update","修改",true),
	DELETE("commom_delete","删除",true)
	
	
	;
	
	public String code;
	
	public String name;
	
	public Boolean refreshTableData;
	
	EnumsCommonTableMenu(String code,String name,Boolean refreshTableData){
		
		this.code = code;
		this.name = name;
		this.refreshTableData =refreshTableData;
		
	}
}
