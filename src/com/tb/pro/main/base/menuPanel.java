package com.tb.pro.main.base;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BoxLayout;
import javax.swing.JScrollPane;
import javax.swing.JTree;

import com.sun.org.apache.bcel.internal.generic.NEW;
import com.tb.pro.Main;
import com.tb.pro.common.BasePanel;
import com.tb.pro.common.Constant;
import com.tb.pro.main.OfficeListPanel;
import com.tb.pro.main.TestFileDBListPanel;
import com.tb.pro.main.UserListPanel;
import com.tb.pro.main.sys.MainViewPanel;
import com.tb.pro.utils.JTreeBean;
import com.tb.pro.utils.JTreeUtils;

/**
 * 菜单配置panel
 * @author tb
 *
 */
public class menuPanel extends BasePanel{
	
	
	public menuPanel(Object parent) {
		super(parent);
		// TODO Auto-generated constructor stub
	}

	@Override
	protected void addCompont() {
		
		LeftPanel leftPanel = (LeftPanel) parent;
		Main main = (Main) leftPanel.parent;
		
		JTreeUtils jTreeUtils = new JTreeUtils();
		//============菜单配置 start==============================
		if (Constant.DB.beFileDB()) {
			//文件数据库示例
			jTreeUtils.putItem("文件数据库测试", "", "",  
					new JTreeUtils()
					.putItem("列表测试",TestFileDBListPanel.class.getName(), null)
					.getJTreeBeans());
			//将面板加入到右侧内容面板中
			new TestFileDBListPanel(main.rightPanel).addToParent();
		}else {
			//正常mysql数据库示例
			jTreeUtils
			.putItem("首页", MainViewPanel.class.getName(), null)
			.putItem("系统管理", "sysmanager", ""
					, new JTreeUtils()
					.putItem("用户管理", UserListPanel.class.getName(), null)
					.putItem("机构管理", OfficeListPanel.class.getName(), null)
					.getJTreeBeans())
			.putItem("商品管理", "goodsmanager", ""
					, new JTreeUtils()
					.putItem("商品列表", "goodsList", "", null)
					.putItem("商品分类", "goodsCategory", "", null)
					.getJTreeBeans());

			//将面板加入到右侧内容面板中
			new MainViewPanel(main.rightPanel).addToParent();
			new UserListPanel(main.rightPanel).addToParent();
			new OfficeListPanel(main.rightPanel).addToParent();
		}
		//============菜单配置 end==============================
		
		JTree jTree = JTreeUtils.getJTree(jTreeUtils.getJTreeBeans());
		JScrollPane jScrollPane = new JScrollPane(jTree);
		
		jPanel.setLayout ( new  BoxLayout (jPanel, BoxLayout.X_AXIS));
		jPanel.add(jScrollPane);
		
		setComponent("jTree", jTree);
		setComponent("jScrollPane", jScrollPane);
	}

	@Override
	protected void addListener() {
		
		  JTree jTree = (JTree) getComponent("jTree");
		  jTree.addMouseListener(new MouseAdapter() {

			@Override
			public void mouseClicked(MouseEvent e) {
				
				if(e.getSource() == jTree) {//切换数据视图
					JTreeBean selectedNode = (JTreeBean) jTree.getLastSelectedPathComponent();
					if (selectedNode != null && selectedNode.getChildCount() == 0) {
						
						String panelName = selectedNode.getPanelName();
						//切换右侧显示panel
						LeftPanel leftPanel = (LeftPanel) parent;
						Main main = (Main) leftPanel.parent;
						main.rightPanel.changePanel(panelName);
					}
				}
				
			}
			  
		  });
		
	}

	

	
}
