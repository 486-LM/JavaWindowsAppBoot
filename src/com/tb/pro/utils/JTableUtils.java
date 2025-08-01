package com.tb.pro.utils;

import java.awt.Dimension;
import java.util.Enumeration;
import java.util.List;
import java.util.Map;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.TableColumn;
import javax.swing.table.TableColumnModel;

import com.google.common.collect.Lists;

public class JTableUtils {

	/**
	 * 取jtable表格对象
	 * @param titles 表格列名 object[]
	 * @param datas 数据 object[][]
	 * @param width table宽度
	 * @param height table高度
	 * @return
	 */
	public static JTable getTable(Object[] titles,Object[][] datas,int width,int height) {

		
		
		JTable table = new JTable(datas,titles); 
		table.setPreferredScrollableViewportSize(new Dimension(width, height)); 

		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); 
		
		table.setEnabled(false);//禁止编辑
		
		return table;
	}
	
	/**
	 * 取jtable表格对象
	 * @param titles 表格列名 object[]
	 * @param keys 表格列名对应的数据库column的name
	 * @param hideColumnIndex 隐藏列
	 * @param datas 数据list<map>
	 * @param width table的宽度
	 * @param height table的高度
	 * @return
	 */
	public static JTable getTable(Object[] titles,String[] keys,int hideColumnIndex,List<Map<String, Object>> datas,int width,int height) {

		JTable table = getTable(titles, keys, hideColumnIndex, datas);
		table.setPreferredScrollableViewportSize(new Dimension(width, height)); 
		
		return table;
	}
	
	/**
	 * 取jtable表格对象
	 * @param titles 表格列名 object[]
	 * @param keys 表格列名对应的数据库column的name
	 * @param hideColumnIndex 隐藏列
	 * @param datas 数据list<map>
	 * @return
	 */
	public static JTable getTable(Object[] titles,String[] keys,int hideColumnIndex,List<Map<String, Object>> datas) {
		return getTable(titles, keys, hideColumnIndex, datas, null);
	}
	
	/**
	 * 取jtable表格对象
	 * @param titles 表格列名 object[]
	 * @param keys 表格列名对应的数据库column的name
	 * @param hideColumnIndex 隐藏列
	 * @param datas 数据list<map>
	 * @param maxRowNumber 最大行数，如果原来的数据超过了最大行数，那么会对数据进行折叠，以重复列的形式展示
	 * @return
	 */
	public static JTable getTable(Object[] titles,String[] keys,int hideColumnIndex,List<Map<String, Object>> datasPara,Integer maxRowNumber) {

		List<Map<String, Object>> datas = datasPara;
		List<Integer> hideColumnIndexList = Lists.newArrayList(hideColumnIndex);
		if (maxRowNumber != null) {
			//对数据进行拆分
			List<List<Map<String, Object>>> parLists = Lists.partition(datasPara, maxRowNumber);
			//取第一个列表的数据作为基本数据组，剩下的加入到第一个列表数据中
			datas = parLists.get(0);
			String[] newKeys = new String[parLists.size()*keys.length];
			Object[] newTitles = new Object[parLists.size()*keys.length];
			if (parLists.size() > 1) {
				for (int i = 1; i < parLists.size(); i++) {
					List<Map<String,Object>> parList = parLists.get(i);
					for (int j = 0; j < datas.size(); j++) {
						Map<String, Object> dataMap = datas.get(j);
						if (parList.size() > j) {
							Map<String, Object> parDataMap = parList.get(j);
							for (int k = 0; k < keys.length; k++) {
								//植入列
								dataMap.put(keys[k]+"_"+i, parDataMap.get(keys[k]));
								//植入列列标
								Integer index = (keys.length)*i+k;
								//维护key
								newKeys[k] = keys[k];
								newKeys[index] = keys[k]+"_"+i;
								//维护列名
								newTitles[k] = titles[k];
								newTitles[index] = titles[k]+"_"+i;
								if (k == hideColumnIndex) {
									//隐藏列
									if (!hideColumnIndexList.contains(index)) {
										hideColumnIndexList.add(index);
									}
								}
							}
						}
					}
				}
				keys = newKeys;
				titles = newTitles;
			}
		}
		
		
		Object[][] datas2 = new Object[datas.size()][];
		
		for(int index=0; index<datas.size(); index++) {
			
			Object[] data = new Object[keys.length];
			
			Map<String, Object> item = datas.get(index);
			for(int index2=0; index2<keys.length; index2++) {
				
				data[index2] = item.get(keys[index2]);
				
			}
			
			datas2[index] = data;
		}
		
		return getTable(titles, hideColumnIndexList, datas2);
	}
	
	/**
	 * 取jtable表格对象
	 * @param titles 表格列名 object[]
	 * @param keys 表格列名对应的数据库column的name
	 * @param idColumnIndex 表格id所在列索引
	 * @param datas 数据list<map>
	 * @return
	 */
	public static JTable getTable(Object[] titles,List<Integer> hideColumnIndexList,Object[][] datas2) {

		JTable table = new JTable(datas2,titles){
            /**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			public boolean isCellEditable(int row, int column)
            {
				
                  return false;
                       
            }//表格不允许被编辑
			
        };
		//table.setPreferredScrollableViewportSize(new Dimension(width, height)); 
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); 
		
		TableColumnModel tableColumnModel = table.getColumnModel();
		Enumeration<TableColumn> enumerations = tableColumnModel.getColumns();
		int index = 0;
		while (enumerations.hasMoreElements()) {
			TableColumn tableColumn = (TableColumn) enumerations.nextElement();
			
			if (hideColumnIndexList.contains(index)) {
				//隐藏id列
				tableColumn.setMinWidth(0);
				tableColumn.setMaxWidth(0);
			}else {
				tableColumn.setMinWidth(100);
			}
			index ++;
		}
		
		return table;
	}
	
	/**
	 * 取jtable表格对象
	 * @param titles 表格列名 object[]
	 * @param keys 表格列名对应的数据库column的name
	 * @param idColumnIndex 表格id所在列索引
	 * @param datas 数据list<map>
	 * @param width table的宽度
	 * @param height table的高度
	 * @return
	 */
	public static JScrollPane getJScrollPaneTable(Object[] titles,String[] keys,int idColumnIndex,List<Map<String, Object>> datas,int width,int height) {

		JTable table = getTable(titles, keys, idColumnIndex, datas, width, height);
		table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF); // 关闭自动调整
		//table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS); // 自动调整所有列宽
		
		JScrollPane jScrollPane = new JScrollPane(table);
		jScrollPane.setSize(new Dimension(width, height));
		
		return jScrollPane;
	}
	
	/**
	 * 取jtable表格对象
	 * @param titles 表格列名 object[]
	 * @param keys 表格列名对应的数据库column的name
	 * @param idColumnIndex 表格id所在列索引
	 * @param datas 数据list<map>
	 * @param width table的宽度
	 * @param height table的高度
	 * @return
	 */
	public static JScrollPane getJScrollPaneTable(JTable table,int width,int height) {

		table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF); // 关闭自动调整
		//table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS); // 自动调整所有列宽
		
		JScrollPane jScrollPane = new JScrollPane(table);
		jScrollPane.setSize(new Dimension(width, height));
		
		return jScrollPane;
	}
}
