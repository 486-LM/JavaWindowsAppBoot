package com.tb.pro.dao;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.tb.pro.common.dbmodel.fileDBModel.FileDbBuild;
import com.tb.pro.common.tbToolsCommonResult.TbToolsCommonResult;

import net.sf.json.JSONObject;

public class TestFileDao{
	
	FileDbBuild dbBuildImpl = new FileDbBuild();

	public TbToolsCommonResult<List<Map<String, Object>>> findList(String name){
		TbToolsCommonResult<List<Map<String, Object>>> datas = dbBuildImpl.findAllList("test",null);
		return datas;
	}
	
	public TbToolsCommonResult<Integer> delete(String id){
		TbToolsCommonResult<Integer> datas = dbBuildImpl.delete("test",id);
		return datas;
	}

	public void inset(String id, String name, String sort) {
		dbBuildImpl.insert("test",id,name,sort);
	}

	public int update(String id, String name, String sort) {
		
		JSONObject jsonObject = new JSONObject()
				.element("id", id)
				.element("nane", name)
				.element("sort", sort);
		List<JSONObject> rows = new ArrayList<JSONObject>();
		rows.add(jsonObject);
		dbBuildImpl.update("test",rows);
		return 0;
	}

	public TbToolsCommonResult<Map<String, Object>> get(String id) {
		return dbBuildImpl.get("test", "id", id);
	}
}
