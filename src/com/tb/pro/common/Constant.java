package com.tb.pro.common;

import com.tb.pro.common.enums.EnumsDataBaseModel;

public class Constant {
	
	public static class DB{

		//设置数据库类型 mysql/pg
		public static final EnumsDataBaseModel DB_TYPE = EnumsDataBaseModel.MYSQL;
		
		/**
		 * 是否启用文件数据库，文件数据库与db数据库可以同时使用
		 * @return
		 */
		public static boolean useFileDB() {
			return true;
		}
		/**
		 * 文件数据配置信息
		 * @author tangbin
		 * @date 2025年4月21日
		 */
		public static class FILE_DB{
			
			public static String path = "";
			
		};
		
	}
	/**
	 * 登录密码字段名
	 */
	public static final String LOGIN_PWD_CLOUMNNAME = "login_pwd";

	/**
	 * adminId
	 */
	public static final String USER_ADMIN_ID = "1";
	
}
