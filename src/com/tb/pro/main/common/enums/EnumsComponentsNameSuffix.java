package com.tb.pro.main.common.enums;

/**
 * 组件名附加尾缀
 * @author tangbin
 * @date 2025年5月15日
 */
public enum EnumsComponentsNameSuffix {
	TextField("TextField","文本属性名尾缀"),
	TextLabel("TextLabel","文本标签名尾缀"),
	ButtonField("ButtonField","按钮名尾缀"),
	FileButtonField("FileButtonField","文件按钮名尾缀"),
	
	
	;
	
	public String nameSuffix;
	
	EnumsComponentsNameSuffix(String nameSuffix,String desc){
		
		this.nameSuffix = nameSuffix;
		
	}
	
}
