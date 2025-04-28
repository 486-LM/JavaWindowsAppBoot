package com.tb.pro.common.dbmodel.mysqlModel;

import org.apache.log4j.Logger;

public class TestJdbc extends JdbcBuild{

	private Logger log = Logger.getLogger(TestJdbc.class);
	
	public void test01(){
		log.info(this.findAllList("select*from sys_user where name like ?", "%1%"));
	}
	
	public static void main(String[] args) {
		new TestJdbc().test01();
	}
}
