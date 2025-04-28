package com.tb.pro.common;

import com.tb.pro.common.enums.EnumsDataBaseModel;

public class Constant {
	
	public static class DB{

		//设置数据库类型 mysql/fileDB
		public static final EnumsDataBaseModel DB_TYPE = EnumsDataBaseModel.FileDB;
		
		public static boolean beFileDB() {
			return EnumsDataBaseModel.FileDB.compareTo(DB_TYPE) == 0;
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
