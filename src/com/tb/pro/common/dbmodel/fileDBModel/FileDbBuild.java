package com.tb.pro.common.dbmodel.fileDBModel;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import com.coolsn.modules.tb.fileDB.DBHandle;
import com.coolsn.modules.tb.fileDB.DBTableHandle;
import com.tb.pro.common.dbmodel.DBBuildImpl;
import com.tb.pro.common.tbToolsCommonResult.TbToolsCommonResult;

import net.sf.json.JSONObject;

public abstract class FileDbBuild implements DBBuildImpl{
	
	public static DBHandle dbHandle = null;
	
	public static void init(String dbfilePath) {
		
		dbHandle = DBHandle.load(dbfilePath);
		
	}

	/**
	 * params
	 * int idnex,String column,Object value
	 */
	@Override
	public TbToolsCommonResult<Integer> getupdate(String tableName, Object... params) {

		TbToolsCommonResult<Integer> tbToolsCommonResult = new TbToolsCommonResult<Integer>();
		
		try {

			DBTableHandle dbTableHandle = dbHandle.getTable(tableName);
			dbTableHandle.updateValue((int)params[0], params[1].toString(), params[2]);
			
			return tbToolsCommonResult.success(null);
		} catch (Exception e) {
			return tbToolsCommonResult.error(e.getLocalizedMessage());
		}
	}

	@Override
	public TbToolsCommonResult<Map<String, Object>> getForMap(String tableName, Object... params) {
		
		TbToolsCommonResult<Map<String, Object>> tbToolsCommonResult = new TbToolsCommonResult<Map<String, Object>>();
		
		try {
			DBTableHandle dbTableHandle = dbHandle.getTable(tableName);
			JSONObject jsonObject = dbTableHandle.find(params[1].toString(), params[2].toString());
			return tbToolsCommonResult.success(jsonObject);
		} catch (Exception e) {
			return tbToolsCommonResult.error(e.getLocalizedMessage());
		}
		
		
		
	}

	@Override
	public TbToolsCommonResult<List<Map<String, Object>>> findAllList(String tableName, Object... params) {
		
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
			return tbToolsCommonResult.success(resList);
			
		} catch (Exception e) {
			return tbToolsCommonResult.error(e.getLocalizedMessage());
		}
		
	}

	@Override
	public TbToolsCommonResult<Boolean> findAllBoolean(String sql, Object... params) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public TbToolsCommonResult<Boolean> updateAllForBoolean(String sql, Object... params) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public TbToolsCommonResult<Vector<Object>> findNames(String sql, Object... params) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public TbToolsCommonResult<Vector<Vector<Object>>> findData(String sql, Object... params) {
		// TODO Auto-generated method stub
		return null;
	}

	
	
}
