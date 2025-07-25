package com.tb.pro;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Map;

import javax.swing.JFrame;
import javax.swing.JLabel;

import com.google.common.collect.Maps;
import com.tb.pro.common.Constant;
import com.tb.pro.main.base.BottomPanel;
import com.tb.pro.main.base.LeftPanel;
import com.tb.pro.main.base.RightPanel;
import com.tb.pro.main.base.TopPanel;
import com.tb.pro.main.common.enums.EnumsComponentsType;
import com.tb.pro.main.entity.ComponentsInfo;
import com.tb.pro.main.sys.FileDBInfoFormPanel;
import com.tb.pro.main.sys.LogInfoPanel;
import com.tb.pro.main.sys.LoginFormPanel;
import com.tb.pro.utils.LogUtils;

/**
 * 运行入口
 * @author tb
 *
 */
public class Main extends JFrame{

	public static Map<String, ComponentsInfo> allComponentInstance = Maps.newHashMap();
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private int mainSizeHeight=850;
	private int mainSizeWidth=820;
	
	public TopPanel topPanel;
	public LeftPanel leftPanel;
	public RightPanel rightPanel;
	public BottomPanel bottomPanel;
	public LoginFormPanel loginFormPanel;
	public LogInfoPanel logInfoPanel;
	public ComponentsInfo rootComponentsInfo = new ComponentsInfo("root", "root", EnumsComponentsType.Root,null, null, this);
	public ComponentsInfo thisComponentsInfo = new ComponentsInfo("main", "main", EnumsComponentsType.Main,rootComponentsInfo, rootComponentsInfo, this);
	
	public Main(String title) {

		allComponentInstance.put("main.main", thisComponentsInfo);
		this.init(title);
		this.addComponents();
		this.addListener();
		
		this.setVisible(true);
	}
	
	public void init(String title) {
		
		this.setTitle(title);
		this.setSize(mainSizeWidth,mainSizeHeight);
		this.setLocationRelativeTo(null);
		this.setLayout(new BorderLayout());
		this.setVisible(true);
		this.setResizable(true);
		
	}
	
	public void addListener() {
		this.addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				/*int i = JOptionPane.showConfirmDialog(null, "are you sure",
						"ddd", JOptionPane.YES_NO_OPTION);
				
				if (i == JOptionPane.OK_OPTION) {
					System.exit(0);
				}*/

				System.exit(0);
			}
		});
		
		this.addComponentListener(new ComponentAdapter(){
			@Override public void componentResized(ComponentEvent e){
				
			}});
	}
	
	public void addComponents() {
		
		logInfoPanel = new LogInfoPanel("logInfoPanel", thisComponentsInfo, thisComponentsInfo,false);
		logInfoPanel.dialog();

		loginFormPanel = new LoginFormPanel("loginFormPanel", thisComponentsInfo, thisComponentsInfo,false);
		
		if (Constant.DB.beFileDB()) {
			//文件数据库模式，需要输入文件数据库的路径
			FileDBInfoFormPanel fileDBInfoFormPanel = new FileDBInfoFormPanel("fileDBInfoFormPanel", thisComponentsInfo, thisComponentsInfo,false);
			fileDBInfoFormPanel.dialog();
			
			loginFormPanel.loginSuccess = true;
			
		}else {
			if (false) {
				//显示登录界面
				loginFormPanel.dialog();
			}else {
				loginFormPanel.loginSuccess = true;
			}
		}

		if (loginFormPanel.loginSuccess) {
			
			topPanel = new TopPanel("topPanel", thisComponentsInfo, thisComponentsInfo,false);
			leftPanel = new LeftPanel("leftPanel", thisComponentsInfo, thisComponentsInfo,false);
			rightPanel= new RightPanel("rightPanel", thisComponentsInfo, thisComponentsInfo,false);
			bottomPanel = new BottomPanel("bottomPanel", thisComponentsInfo, thisComponentsInfo,false);
			
			topPanel.setComponent(topPanel.thisComponentsInfo);
			leftPanel.setComponent(leftPanel.thisComponentsInfo);
			rightPanel.setComponent(rightPanel.thisComponentsInfo);
			bottomPanel.setComponent(bottomPanel.thisComponentsInfo);
			
			this.add(topPanel.getPanel(),BorderLayout.NORTH);
			this.add(leftPanel.getPanel(),BorderLayout.WEST);
			this.add(rightPanel.getPanel(), BorderLayout.CENTER);
			this.add(bottomPanel.getPanel(), BorderLayout.SOUTH);
			
		}
	}
	
	public static Main getMain() {
		return (Main) allComponentInstance.get("main.main").getComponent();
	}
	
	public static void main(String[] args) {
		
		new Main("测试");
		
	}
}
