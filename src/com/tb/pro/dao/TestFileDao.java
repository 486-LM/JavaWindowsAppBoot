package com.tb.pro.dao;

import java.util.List;
import java.util.Map;

import com.tb.pro.common.dbmodel.fileDBModel.FileDbBuild;
import com.tb.pro.common.tbToolsCommonResult.TbToolsCommonResult;

public class TestFileDao{
	
	FileDbBuild dbBuildImpl = new FileDbBuild();

	public TbToolsCommonResult<List<Map<String, Object>>> findList(String name){
		TbToolsCommonResult<List<Map<String, Object>>> datas = dbBuildImpl.findAllList("test",null);
		return datas;
	}
	
}
