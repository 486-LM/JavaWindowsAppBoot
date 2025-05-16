package com.tb.pro.common.dbmodel.fileDBModel;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;

import com.coolsn.modules.tb.fileDB.DBHandle;
import com.coolsn.modules.tb.fileDB.DBTableHandle;
import com.tb.pro.common.tbToolsCommonResult.TbToolsCommonResult;

import net.sf.json.JSONObject;

public class FileDbBuild{
	
	public static DBHandle dbHandle = null;
	
	public static void init(String dbfilePath) {
		
		dbHandle = DBHandle.load(dbfilePath);
		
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

			DBTableHandle dbTableHandle = dbHandle.getTable(tableName);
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
		
		try {

			DBTableHandle dbTableHandle = dbHandle.getTable(tableName);
			List<JSONObject> rows = dbTableHandle.getRows();
			for (int i = 0; i < rows.size(); i++) {
				String dbid = rows.get(i).getString("id");
				if (StringUtils.equals(dbid, id)) {
					dbTableHandle.deleteRow(i);
					break;
				}
			}
			dbHandle.commit();
			
			return tbToolsCommonResult.success(null);
		} catch (Exception e) {
			return tbToolsCommonResult.error(e.getLocalizedMessage());
		}
	}
	
	/**
	 * 更新值
	 * @param tableName 表名
	 * @param rows 行数据列表
	 * @return
	 */
	public TbToolsCommonResult<Integer> update(String tableName,List<JSONObject> rows) {

		TbToolsCommonResult<Integer> tbToolsCommonResult = new TbToolsCommonResult<Integer>();
		
		try {

			DBTableHandle dbTableHandle = dbHandle.getTable(tableName);
			dbTableHandle.setRows(rows);
			dbHandle.commit();
			
			return tbToolsCommonResult.success(null);
		} catch (Exception e) {
			return tbToolsCommonResult.error(e.getLocalizedMessage());
		}
	}

	public TbToolsCommonResult<Map<String, Object>> get(String tableName, String columnName,String queryValue) {
		
		TbToolsCommonResult<Map<String, Object>> tbToolsCommonResult = new TbToolsCommonResult<Map<String, Object>>();
		
		try {
			DBTableHandle dbTableHandle = dbHandle.getTable(tableName);
			JSONObject jsonObject = dbTableHandle.find(columnName,queryValue);
			dbHandle.commit();
			return tbToolsCommonResult.success(jsonObject);
		} catch (Exception e) {
			return tbToolsCommonResult.error(e.getLocalizedMessage());
		}
		
		
		
	}

	public TbToolsCommonResult<List<Map<String, Object>>> findAllList(String tableName,Map<String, String> querys) {
		
		TbToolsCommonResult<List<Map<String, Object>>> tbToolsCommonResult = new TbToolsCommonResult<List<Map<String, Object>>>();
		
		try {

			DBTableHandle dbTableHandle = dbHandle.getTable(tableName);
			List<JSONObject> list = dbTableHandle.getRows();
			List<Map<String, Object>> resList = new ArrayList<Map<String,Object>>();
			if (list != null && !list.isEmpty()) {
				for (JSONObject item : list) {
					resList.add(item);
				}
			}
			dbHandle.commit();
			return tbToolsCommonResult.success(resList);
			
		} catch (Exception e) {
			return tbToolsCommonResult.error(e.getLocalizedMessage(),e);
		}
		
	}

	public void insert(String tableName, String id, String name, String sort) {
		DBTableHandle dbTableHandle = dbHandle.getTable(tableName);
		dbTableHandle.addRow(new String[] {"id","name","sort"}, id,name,sort);
		dbHandle.commit();
	}
	
}
