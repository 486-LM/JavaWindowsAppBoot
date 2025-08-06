package com.tb.pro.common.dbmodel;

import com.tb.pro.common.Constant;
import com.tb.pro.common.dbmodel.mysqlModel.JdbcBuild;
import com.tb.pro.common.enums.EnumsDataBaseModel;
import com.tb.pro.utils.LogUtils;

public class DBFactory {

	/**
	 * 数据库
	 * @return
	 */
	public static DBBuildImpl init() {
		if (Constant.DB.DB_TYPE.compareTo(EnumsDataBaseModel.MYSQL) == 0) {
			return new JdbcBuild() {
			};
		}else {
			LogUtils.wrang("未找到合适的数据库模式，请检查Constant.DB.DB_TYPE的配置", DBFactory.class);
		}
		
		return null;
	}
}
