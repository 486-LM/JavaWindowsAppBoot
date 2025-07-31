package com.tb.pro.models.testFileDB.dao;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;

import com.coolsn.modules.tb.tbToolsCommonUtils.model.result.TbToolsCommonResult;
import com.tb.pro.common.dbmodel.fileDBModel.FileDbBuild;

import net.sf.json.JSONObject;

public class TestFileDao{
	
	FileDbBuild dbBuildImpl = new FileDbBuild();

	public TbToolsCommonResult<List<Map<String, Object>>> findList(String name){
		
		
		Map<String, String> querys = new HashMap<String, String>();
		if (StringUtils.isNoneBlank(name)) {
			querys.put("name", name);
		}
		TbToolsCommonResult<List<Map<String, Object>>> datas = dbBuildImpl.findAllList("test",querys);
		return datas;
	}
	
	public TbToolsCommonResult<Integer> delete(String id){
		TbToolsCommonResult<Integer> datas = dbBuildImpl.delete("test",id);
		return datas;
	}

	public void inset(String id, String name, String sort) {
		JSONObject query = new JSONObject()
				.element("id", id)
				.element("name", name)
				.element("sort", sort);
		dbBuildImpl.insert("test",query);
	}

	public int update(String id, String name, String sort) {
		
		JSONObject jsonObject = new JSONObject()
				.element("id", id)
				.element("name", name)
				.element("sort", sort);
		dbBuildImpl.update("test",jsonObject);
		return 1;
	}

	public TbToolsCommonResult<Map<String, Object>> get(String id) {
		return dbBuildImpl.get("test", "id", id);
	}
	
}
