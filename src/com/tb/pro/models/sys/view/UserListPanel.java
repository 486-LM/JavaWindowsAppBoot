package com.tb.pro.models.sys.view;

import java.awt.BorderLayout;
import java.util.List;
import java.util.Map;

import javax.swing.JOptionPane;
import javax.swing.JTable;

import org.apache.commons.lang3.StringUtils;

import com.google.common.collect.Maps;
import com.tb.pro.common.enums.EnumsCommonTableMenu;
import com.tb.pro.main.common.BaseListPanel;
import com.tb.pro.main.common.BasePanel;
import com.tb.pro.main.common.BaseQueryPanel;
import com.tb.pro.main.common.BaseTablePanel;
import com.tb.pro.main.common.enums.EnumsComponentsType;
import com.tb.pro.main.entity.ComponentsInfo;
import com.tb.pro.models.sys.dao.UserDao;
import com.tb.pro.utils.JTableUtils;
import com.tb.pro.utils.LogUtils;

import net.sf.json.JSONArray;

/**
 * 用户列表
 * @author tb
 *
 */
public class UserListPanel extends BaseListPanel{
	
	private UserDao userDao;
	BaseListPanel _this = this;

	public UserListPanel(String instanceName, ComponentsInfo parent, ComponentsInfo box, Boolean followBox) {
		super(instanceName, parent, box, followBox);
	}

	@Override
	protected void init() {
		userDao = new UserDao();
		super.init();
	}
	
	@Override
	protected BaseQueryPanel createQueryPanel(String instanceName,ComponentsInfo parent,ComponentsInfo box) {
		
		BaseQueryPanel baseQueryPanel = new BaseQueryPanel(instanceName,parent,box,false) {
			
			@Override
			protected void addCompont() {
				//添加需要查询的字段
				addTextFieldComponent("name", "姓名");
				addTextFieldComponent("login_name", "登录名");
				
				super.addCompont();
			}

			@Override
			protected void addButtonClick(String name, Object value) {
				
				ComponentsInfo componentsInfo = BasePanel.getComponentCreateIfNotExsit("UserFormPanel", UserFormPanel.class, EnumsComponentsType.BaseFormPanel,_this.thisComponentsInfo, _this.subBoxBasePanel);
				
				if (componentsInfo != null) {
					componentsInfo.getBasePanel().clearForm();
					dialogOpen("添加", 510, 500, componentsInfo);
					
				}
			}

			@Override
			protected void queryButtonClick(String name, Object value) {
				_this.reloadTableData(this.parameters);
			}
			
		};
		return baseQueryPanel;
	}

	
	@Override
	protected BaseTablePanel createTablePanel(String instanceName,ComponentsInfo parent,ComponentsInfo box) {
		
		return new BaseTablePanel(instanceName,parent,box,false) {
			
			@Override
			protected void init() {
				super.init();
				this.jPanel.setLayout(new BorderLayout());
				this.showButtons.addAll(commonButtons);
			}

			@Override
			protected JTable getDataTable(Map<String, Object> parameters) {
				
				String name = getParamenters("name", parameters);
				
				List<Map<String, Object>> datas = userDao.findUsers(name);
				if (datas == null) {
					LogUtils.error(this.thisComponentsInfo,"获取用户数据列表失败：", this.getClass());
					return null;
				}
				JTable table = JTableUtils.getTable(new Object[] {"id","姓名","登录名"}, new String[] {"id","name","login_name"},0, datas);
				
				return table;
				
			}

			@Override
			protected void menuClick(String code,List<Object> dataList) {
		        LogUtils.log(this.thisComponentsInfo,"点击："+code+"，数据："+JSONArray.fromObject(dataList),this.getClass());
		        //id
		        String id = dataList.get(0).toString();
		        
		        if (StringUtils.equals(code, EnumsCommonTableMenu.DELETE.code)) {
					//删除
		        	int c = JOptionPane.showConfirmDialog(null, "确定删除吗？");
                	if (c == JOptionPane.OK_OPTION) {
			        	userDao.deleteUser(id);
					}
		        	
				}else if (StringUtils.equals(code, EnumsCommonTableMenu.DETAIL.code)) {
					//详情
					showMessage("懒得做，自己看TestFileDBListPanel.java的处理逻辑");
					
				}else if (StringUtils.equals(code, EnumsCommonTableMenu.UPDATE.code)) {
					//修改
					Map<String, Object> parameters = Maps.newHashMap();
					parameters.put("id", id);
					ComponentsInfo componentsInfo = BasePanel.getComponentCreateIfNotExsit("UserFormPanel", UserFormPanel.class, EnumsComponentsType.BaseFormPanel,_this.thisComponentsInfo, _this.subBoxBasePanel,parameters);
					
					if (componentsInfo != null) {
						dialogOpen("修改", 510, 500, componentsInfo);
					}
					
				}
			}
		};
	}

}
