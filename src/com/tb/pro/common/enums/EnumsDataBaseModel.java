package com.tb.pro.common.enums;

public enum EnumsDataBaseModel {
	MYSQL("mysql","mysql"),
	FileDB("fileDB","文件保存形式");
	
	public String model;
	
	public String desc;
	
	EnumsDataBaseModel(String model,String desc){
		
		this.model = model;
		this.desc = desc;
		
	}
}
