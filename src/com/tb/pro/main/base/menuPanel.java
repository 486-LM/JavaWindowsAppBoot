package com.tb.pro.main.base;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BoxLayout;
import javax.swing.JScrollPane;
import javax.swing.JTree;

import com.tb.pro.Main;
import com.tb.pro.main.OfficeListPanel;
import com.tb.pro.main.TestFileDBListPanel;
import com.tb.pro.main.UserListPanel;
import com.tb.pro.main.common.BasePanel;
import com.tb.pro.main.common.enums.EnumsComponentsType;
import com.tb.pro.main.entity.ComponentsInfo;
import com.tb.pro.main.sys.MainViewPanel;
import com.tb.pro.utils.JTreeBean;
import com.tb.pro.utils.JTreeUtils;

/**
 * 菜单配置panel
 * @author tb
 *
 */
public class menuPanel extends BasePanel{

	public menuPanel(String instanceName, ComponentsInfo parent, ComponentsInfo box, Boolean followBox) {
		super(instanceName, parent, box, followBox);
	}

	@Override
	protected void addCompont() {

		JTreeUtils jTreeUtils = new JTreeUtils();
		//============菜单配置 start==============================
		//正常mysql数据库示例
		jTreeUtils
		.putItem("首页", "MainViewPanel", null)
		.putItem("文件数据库测试", "", "",  
				new JTreeUtils()
				.putItem("列表测试","TestFileDBListPanel", null)
				.getJTreeBeans())
		.putItem("系统管理", "sysmanager", ""
				, new JTreeUtils()
				.putItem("用户管理", "UserListPanel", null)
				.putItem("机构管理", "OfficeListPanel", null)
				.getJTreeBeans())
		.putItem("商品管理", "goodsmanager", ""
				, new JTreeUtils()
				.putItem("商品列表", "goodsList", "", null)
				.putItem("商品分类", "goodsCategory", "", null)
				.getJTreeBeans())
		
		;

		
		//============菜单配置 end==============================
		
		JTree jTree = JTreeUtils.getJTree(jTreeUtils.getJTreeBeans());
		addSubComponents(new ComponentsInfo("menuTree", "menuTree", EnumsComponentsType.Tree, jTree),false);
		
		JScrollPane jScrollPane = new JScrollPane(jTree);
		addSubComponents(new ComponentsInfo("jScrollPane", "jScrollPane", EnumsComponentsType.scrollpanel, jScrollPane),true);
		
		jPanel.setLayout ( new  BoxLayout (jPanel, BoxLayout.X_AXIS));
		
		
		
	}

	@Override
	protected void addListener() {
		
		  JTree jTree = (JTree) getComponent("menuTree",EnumsComponentsType.Tree).getComponent();
		  jTree.addMouseListener(new MouseAdapter() {

			@Override
			public void mouseClicked(MouseEvent e) {
				
				if(e.getSource() == jTree) {//切换数据视图
					JTreeBean selectedNode = (JTreeBean) jTree.getLastSelectedPathComponent();
					if (selectedNode != null && selectedNode.getChildCount() == 0) {
						
						String panelName = selectedNode.getPanelName();
						//切换右侧显示panel
						getMainPanel().rightPanel.changePanel(panelName);
					}
				}
				
			}
			  
		  });
		
	}

	

	
}
