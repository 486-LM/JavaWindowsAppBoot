package com.tb.pro.common.enums;

public enum EnumsDataBaseModel {
	MYSQL("mysql","mysql"),
	FileDB("fileDB","pgsql"),
	pgsql("pgsql","pgsql");
	
	public String model;
	
	public String desc;
	
	EnumsDataBaseModel(String model,String desc){
		
		this.model = model;
		this.desc = desc;
		
	}
}
