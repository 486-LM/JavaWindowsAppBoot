package com.tb.pro.models.sys.dao;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;

import com.coolsn.modules.tb.tbToolsCommonUtils.model.result.TbToolsCommonResult;
import com.tb.pro.common.dbmodel.DBBuildImpl;
import com.tb.pro.common.dbmodel.DBFactory;

public class OfficeDao{
	
	DBBuildImpl dbBuildImpl = DBFactory.init();

	public List<Map<String, Object>> findList(String name){
		
		
		StringBuffer sBuffer = new StringBuffer();
		
		sBuffer.append("select*from sys_office WHERE 1=1 ");
		if (StringUtils.isNotBlank(name)) {
			
			sBuffer.append(" AND name LIKE ? ");
			name = "%"+name+"%";
			
		}
		TbToolsCommonResult<List<Map<String, Object>>> datas = dbBuildImpl.findAllList(sBuffer.toString(),name);
		if (!datas.isSuccess()) {
			throw new RuntimeException(datas.getMessage());
		}
		
		return datas.getData();
	}
	
	public Integer insertOffice(String id,String name,String sort) throws SQLException{
		
		
		StringBuffer sBuffer = new StringBuffer();
		
		sBuffer.append("insert into sys_office(id,name,sort) values(?,?,?) ");
		
		TbToolsCommonResult<Integer> res = dbBuildImpl.getupdate(sBuffer.toString(),id,name, sort);
		if (!res.isSuccess()) {
			throw new RuntimeException(res.getMessage());
		}
		
		
		return res.getData();
	}
	
	public Map<String, Object> getOffice(String id) throws SQLException{
		
		
		StringBuffer sBuffer = new StringBuffer();
		
		sBuffer.append("select * from sys_office where id = ?");
		
		TbToolsCommonResult<Map<String, Object>> res =  dbBuildImpl.getForMap(sBuffer.toString(), id);
		if (!res.isSuccess()) {
			throw new RuntimeException(res.getMessage());
		}
		return res.getData();
	}
	
	public Integer updateOffice(String id,String name,String sort) throws SQLException{
		
		
		StringBuffer sBuffer = new StringBuffer();
		
		sBuffer.append("update sys_office set name=?,sort=? where id = ?");
		
		TbToolsCommonResult<Integer> res = dbBuildImpl.getupdate(sBuffer.toString(), name,sort,id);
		if (!res.isSuccess()) {
			throw new RuntimeException(res.getMessage());
		}
		return res.getData();
	}

	public Integer delete(String id) {
		
		StringBuffer sBuffer = new StringBuffer();
		
		sBuffer.append("delete from sys_office where id = ?");
		
		TbToolsCommonResult<Integer> res = dbBuildImpl.getupdate(sBuffer.toString(),id);
		if (!res.isSuccess()) {
			throw new RuntimeException(res.getMessage());
		}
		return res.getData();
		
	}
}
