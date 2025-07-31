package com.tb.pro.main.common.enums;

/**
 * 组件类型
 * @author tangbin
 * @date 2025年5月15日
 */
public enum EnumsComponentsType {
	Text("text","文本"),
	TextLabel("textLabel","文本标签组"),//类似于表单的元素
	Label("label","标签"),
	ButtonNormal("buttonNormal","普通按钮"),
	ButtonFile("buttonFile","文件按钮"),
	ButtonFileLabel("ButtonFileLabel","文件按钮标签组"),
	Table("table","表格"),
	Tree("tree","树"),
	scrollpanel("scrollpanel","滚动条"),
	
	groupComponents("groupComponents","组件组合"),
	

	BasePanel("basePanel","自定义panel基础类"),
	BaseDetailPanel("BaseDetailPanel","自定义panel类"),
	BaseFormPanel("BaseFormPanel","自定义panel类"),
	BaseListPanel("BaseListPanel","自定义panel类"),
	BaseQueryPanel("BaseQueryPanel","自定义panel类"),
	BaseTablePanel("BaseTablePanel","自定义panel类"),
	BaseDialogPanel("BaseDialogPanel","自定义panel类"),

	Main("main","main类"),
	Root("root","跟容器"),
	
	;
	
	public String type;
	
	EnumsComponentsType(String type,String desc){
		this.type = type;
	}
	
}
