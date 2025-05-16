package com.tb.pro.common.dbmodel;

import com.tb.pro.common.Constant;
import com.tb.pro.common.dbmodel.mysqlModel.JdbcBuild;
import com.tb.pro.common.enums.EnumsDataBaseModel;
import com.tb.pro.utils.LogUtils;

public class DBFactory {

	/**
	 * 文件库和数据库查询上区别很大，要做无缝兼容很麻烦，所以只是做了demo来看看，实际用的时候选择用其中一套，把另一套的demo的panel去了
	 * @return
	 */
	public static DBBuildImpl init() {
		if (Constant.DB.DB_TYPE.compareTo(EnumsDataBaseModel.MYSQL) == 0) {
			return new JdbcBuild() {
			};
		}else {
			LogUtils.error("未找到合适的数据库模式", DBFactory.class);
		}
		
		return null;
	}
}
