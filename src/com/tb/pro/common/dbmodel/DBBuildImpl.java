package com.tb.pro.common.dbmodel;

import java.util.List;
import java.util.Map;
import java.util.Vector;

import com.tb.pro.common.enums.EnumsDataBaseModel;
import com.tb.pro.common.tbToolsCommonResult.TbToolsCommonResult;

public interface DBBuildImpl {
	/**
	 * 更新
	 * @param sql
	 * @param params
	 * @return
	 */
	public TbToolsCommonResult<Integer> getupdate(String sql,Object... params);
	/**
	 * 查询
	 * @param sql
	 * @param params
	 * @return
	 */
	public TbToolsCommonResult<Map<String, Object>> getForMap(String sql,Object...params);
	/**
	 * 查询
	 * @param sql
	 * @param params
	 * @return
	 */
	public TbToolsCommonResult<List<Map<String, Object>>> findAllList(String sql, Object... params);

	/**
	 * 封装select查询语句返回boolean型
	 * 
	 */
	public TbToolsCommonResult<Boolean> findAllBoolean(String sql, Object... params);

	/**
	 * 封装insert，update，delete方法
	 * 
	 */
	public TbToolsCommonResult<Boolean> updateAllForBoolean(String sql, Object... params);
	/**
	 * 
	 * 获取一个vector类型的列名集合
	 * 
	 * 
	 */
	public TbToolsCommonResult<Vector<Object>> findNames(String sql, Object... params);
	
	/**
	 * 获取vector<Vector<Object>>类型的数据
	 * 
	 */
	public TbToolsCommonResult<Vector<Vector<Object>>> findData(String sql,Object...params);
	
}
