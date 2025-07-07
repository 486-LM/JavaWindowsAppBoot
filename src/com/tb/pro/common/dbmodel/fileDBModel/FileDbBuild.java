package com.tb.pro.common.dbmodel.fileDBModel;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.collections.map.HashedMap;

import com.coolsn.modules.tb.fileDB.DBHandle;
import com.coolsn.modules.tb.fileDB.DBTableHandle;
import com.coolsn.modules.tb.tbToolsCommonUtils.model.result.TbToolsCommonResult;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

public class FileDbBuild{
	
	public static DBHandle dbHandle = null;
	
	public static TbToolsCommonResult<DBHandle> init(String dbfilePath) {
		
		TbToolsCommonResult<DBHandle> dbCommonResult = DBHandle.load(dbfilePath);
		if (!dbCommonResult.isSuccess()) {
			return dbCommonResult;
		}
		
		dbHandle = dbCommonResult.getData();
		
		return dbCommonResult;
	}

	/**
	 * 插入
	 * @param tableName 表名
	 * @param columns 列名
	 * @param values 列值
	 * @return
	 */
	public TbToolsCommonResult<Integer> add(String tableName,String[] columns,Object...values) {

		TbToolsCommonResult<Integer> tbToolsCommonResult = new TbToolsCommonResult<Integer>();
		
		try {

			TbToolsCommonResult<DBTableHandle> dbTableHandleCommonResult = dbHandle.getTable(tableName);
			if (!dbTableHandleCommonResult.isSuccess()) {
				return tbToolsCommonResult.transErrorData(dbTableHandleCommonResult);
			}
			DBTableHandle dbTableHandle = dbTableHandleCommonResult.getData();
			
			dbTableHandle.addRow(columns, values);
			dbHandle.commit();
			return tbToolsCommonResult.success(null);
		} catch (Exception e) {
			return tbToolsCommonResult.error(e.getLocalizedMessage());
		}
	}
	
	/**
	 * 删除
	 * @param tableName 表名
	 * @param id 索引
	 * @return
	 */
	public TbToolsCommonResult<Integer> delete(String tableName,String id) {

		TbToolsCommonResult<Integer> tbToolsCommonResult = new TbToolsCommonResult<Integer>();
		
		TbToolsCommonResult<DBTableHandle> dbTableHandleCommonResult = dbHandle.getTable(tableName);
		if (!dbTableHandleCommonResult.isSuccess()) {
			return tbToolsCommonResult.transErrorData(dbTableHandleCommonResult);
		}
		DBTableHandle dbTableHandle = dbTableHandleCommonResult.getData();
		
		//查找索引
		Integer index = dbTableHandle.indexOf("id", id);
		if (index == null) {
			return tbToolsCommonResult.error("未找到id为【"+id+"】的数据！");
		}
		dbTableHandle.deleteRow(index);
		
		dbHandle.commit();
		
		return tbToolsCommonResult.success(1);
	}
	
	/**
	 * 更新值
	 * @param tableName 表名
	 * @param rows 行数据列表
	 * @return
	 */
	public TbToolsCommonResult<Integer> update(String tableName,JSONObject row) {

		TbToolsCommonResult<Integer> tbToolsCommonResult = new TbToolsCommonResult<Integer>();
		
		TbToolsCommonResult<DBTableHandle> dbTableHandleCommonResult = dbHandle.getTable(tableName);
		if (!dbTableHandleCommonResult.isSuccess()) {
			return tbToolsCommonResult.transErrorData(dbTableHandleCommonResult);
		}
		DBTableHandle dbTableHandle = dbTableHandleCommonResult.getData();
		
		//查找索引
		String id = row.getString("id");
		Integer index = dbTableHandle.indexOf("id", id);
		if (index == null) {
			return tbToolsCommonResult.error("未找到id为【"+id+"】的数据！");
		}
		
		dbTableHandle.updateValue(index, row);
		
		dbHandle.commit();
		
		return tbToolsCommonResult.success(1);
	}

	public TbToolsCommonResult<Map<String, Object>> get(String tableName, String columnName,String queryValue) {
		
		TbToolsCommonResult<Map<String, Object>> tbToolsCommonResult = new TbToolsCommonResult<Map<String, Object>>();
		
		TbToolsCommonResult<DBTableHandle> dbTableHandleCommonResult = dbHandle.getTable(tableName);
		if (!dbTableHandleCommonResult.isSuccess()) {
			return tbToolsCommonResult.transErrorData(dbTableHandleCommonResult);
		}
		DBTableHandle dbTableHandle = dbTableHandleCommonResult.getData();
		
		JSONObject jsonObject = dbTableHandle.find(columnName,queryValue);

		return tbToolsCommonResult.success(jsonObject);
		
		
		
	}

	public TbToolsCommonResult<List<Map<String, Object>>> findAllList(String tableName,Map<String, String> querys) {
		
		TbToolsCommonResult<List<Map<String, Object>>> tbToolsCommonResult = new TbToolsCommonResult<List<Map<String, Object>>>();
		
		TbToolsCommonResult<DBTableHandle> dbTableHandleCommonResult = dbHandle.getTable(tableName);
		if (!dbTableHandleCommonResult.isSuccess()) {
			return tbToolsCommonResult.transErrorData(dbTableHandleCommonResult);
		}
		DBTableHandle dbTableHandle = dbTableHandleCommonResult.getData();
		List<JSONObject> resJsonList = dbTableHandle.find(JSONObject.fromObject(querys));
		
		List<Map<String, Object>> resList = new ArrayList<>();
		if (resJsonList != null && !resJsonList.isEmpty()) {
			resList = resJsonList.stream().map(x->{
				return (Map<String, Object>)JSONObject.toBean(x, Map.class);
			}).collect(Collectors.toList());
		}

		return tbToolsCommonResult.success(resList);
		
	}

	public TbToolsCommonResult<Integer> insert(String tableName, JSONObject row) {

		TbToolsCommonResult<Integer> tbToolsCommonResult = new TbToolsCommonResult<Integer>();
		
		TbToolsCommonResult<DBTableHandle> dbTableHandleCommonResult = dbHandle.getTable(tableName);
		if (!dbTableHandleCommonResult.isSuccess()) {
			return tbToolsCommonResult.transErrorData(dbTableHandleCommonResult);
		}
		DBTableHandle dbTableHandle = dbTableHandleCommonResult.getData();
		
		dbTableHandle.addRow(row);
		dbHandle.commit();
		
		return tbToolsCommonResult.success(1);
	}
	
}
