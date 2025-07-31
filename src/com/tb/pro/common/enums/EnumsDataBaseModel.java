package com.tb.pro.common.enums;

public enum EnumsDataBaseModel {
	MYSQL("mysql","mysql"),
	pgsql("pgsql","pgsql"),
	NONE("none","不使用数据库模式")
	
	
	;
	
	public String model;
	
	public String desc;
	
	EnumsDataBaseModel(String model,String desc){
		
		this.model = model;
		this.desc = desc;
		
	}
}
