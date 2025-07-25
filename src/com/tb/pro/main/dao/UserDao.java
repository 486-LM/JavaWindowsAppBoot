package com.tb.pro.main.dao;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;

import com.coolsn.modules.tb.tbToolsCommonUtils.model.result.TbToolsCommonResult;
import com.tb.pro.common.Constant;
import com.tb.pro.common.dbmodel.DBBuildImpl;
import com.tb.pro.common.dbmodel.DBFactory;

public class UserDao{
	
	DBBuildImpl dbBuildImpl = DBFactory.init();

	/**
	 * 取用户列表
	 * @param name
	 * @return
	 */
	public List<Map<String, Object>> findUsers(String name){
		
		
		StringBuffer sBuffer = new StringBuffer();
		
		sBuffer.append("select*from sys_user WHERE 1=1 ");
		if (StringUtils.isNotBlank(name)) {
			
			sBuffer.append(" AND name LIKE ? ");
			name = "%"+name+"%";
			
		}
		TbToolsCommonResult<List<Map<String, Object>>> res = dbBuildImpl.findAllList(sBuffer.toString(),name);
		if (!res.isSuccess()) {
			throw new RuntimeException(res.getMessage());
		}
		
		return res.getData();
	}
	
	public int insertUsers(String id,String name,String loginName, String loginPwd) throws SQLException{
		
		
		StringBuffer sBuffer = new StringBuffer();
		
		sBuffer.append("insert into sys_user(id,name,login_name,"+Constant.LOGIN_PWD_CLOUMNNAME+") values(?,?,?,?) ");
		
		TbToolsCommonResult<Integer> res = dbBuildImpl.getupdate(sBuffer.toString(),id,name, loginName,loginPwd);
		
		if (!res.isSuccess()) {
			throw new RuntimeException(res.getMessage());
		}
		
		return res.getData();
	}
	
	public Map<String, Object> getUser(String id) throws SQLException{
		
		
		StringBuffer sBuffer = new StringBuffer();
		
		sBuffer.append("select * from sys_user where id = ?");
		
		TbToolsCommonResult<Map<String, Object>> res = dbBuildImpl.getForMap(sBuffer.toString(), id);
		
		if (!res.isSuccess()) {
			throw new RuntimeException(res.getMessage());
		}
		
		return res.getData();
	}
	
	public int updateUser(String id,String name,String loginName,String loginPwd) throws SQLException{
		
		
		StringBuffer sBuffer = new StringBuffer();
		
		sBuffer.append("update sys_user set name=?,login_name=?,"+Constant.LOGIN_PWD_CLOUMNNAME+"=? where id = ?");
		
		TbToolsCommonResult<Integer> res = dbBuildImpl.getupdate(sBuffer.toString(), name,loginName,loginPwd,id);
		
		if (!res.isSuccess()) {
			throw new RuntimeException(res.getMessage());
		}
		
		return res.getData();
	}
	public int deleteUser(String id) throws SQLException{
		
		
		StringBuffer sBuffer = new StringBuffer();
		
		sBuffer.append("delete from sys_user where id = ?");
		
		TbToolsCommonResult<Integer> res = dbBuildImpl.getupdate(sBuffer.toString(),id);
		
		if (!res.isSuccess()) {
			throw new RuntimeException(res.getMessage());
		}
		
		return res.getData();
	}

	/**
	 * 根据登录名取用户信息
	 * @param loginName
	 * @return
	 */
	public List<Map<String, Object>> findDataByLoginName(String loginName) {
		StringBuffer sBuffer = new StringBuffer();
		
		sBuffer.append("select*from sys_user WHERE login_name = ?");
		
		TbToolsCommonResult<List<Map<String, Object>>> res = dbBuildImpl.findAllList(sBuffer.toString(),loginName);

		if (!res.isSuccess()) {
			throw new RuntimeException(res.getMessage());
		}
		
		return res.getData();
	}
}
