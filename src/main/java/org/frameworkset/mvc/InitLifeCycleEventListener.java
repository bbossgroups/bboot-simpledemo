package org.frameworkset.mvc;
/**
 * Copyright 2008 biaoping.yin
 * <p>
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * <p>
 * http://www.apache.org/licenses/LICENSE-2.0
 * <p>
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
 
import com.frameworkset.common.poolman.util.DBConf;
import com.frameworkset.common.poolman.util.SQLManager;
import com.frameworkset.common.poolman.util.SQLUtil;
import org.frameworkset.spi.BaseApplicationContext;
import org.frameworkset.spi.event.IocLifeCycleEventListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

/**
 * <p>Description: 终端报文web配置管理工程</p>
 * <p>Copyright (c) 2018</p>
 * @Date 2019/4/8 10:42
 * @author biaoping.yin
 * @version 1.0
 */
public class InitLifeCycleEventListener implements IocLifeCycleEventListener {
	private static Logger log = LoggerFactory.getLogger(InitLifeCycleEventListener.class);

	@Override
	public void init(Map<String, String> params) {

	}

	@Override
	public void beforestart() {
        DBConf tempConf = new DBConf();
        tempConf.setPoolname("clickhousedm");//数据源名称  
        tempConf.setDriver("com.github.housepower.jdbc.ClickHouseDriver");//clickhouse驱动  
        tempConf.setJdbcurl("jdbc:clickhouse://100.130.60.4:29000,100.130.60.7:29000,100.130.60.6:29000/vislops?b.enableBalance=true&b.balance=roundbin");
        //数据库账号和口令  
        tempConf.setUsername("default");
        tempConf.setPassword("123456");
        tempConf.setValidationQuery("select 1 ");//数据库连接校验sql  
        //tempConf.setTxIsolationLevel("READ_COMMITTED");
        tempConf.setJndiName("jndi-clickhousedm");
        tempConf.setInitialConnections(3);
        tempConf.setMinimumSize(5);
        tempConf.setMaximumSize(5);
        tempConf.setUsepool(true);
        tempConf.setShowsql(true);
        tempConf.setTimeBetweenEvictionRunsMillis(36000);
        tempConf.setNumTestsPerEvictionRun(6);
        tempConf.setMinEvictableIdleTimeMilli(6000);
        tempConf.setQueryfetchsize(1000);
        SQLManager.startPool(tempConf);
		
		tempConf = new DBConf();
		tempConf.setPoolname("test_dify");//数据源名称  
		tempConf.setDriver("com.mysql.cj.jdbc.Driver");//clickhouse驱动  
		tempConf.setJdbcurl("jdbc:mysql://100.130.60.127:3306/test_dify?useUnicode=true&characterEncoding=utf-8&useSSL=false&rewriteBatchedStatements=true");
		//数据库账号和口令  
		tempConf.setUsername("root");
		tempConf.setPassword("passwd");
		tempConf.setValidationQuery("select 1 ");//数据库连接校验sql  
		//tempConf.setTxIsolationLevel("READ_COMMITTED");
		tempConf.setJndiName("jndi-test_dify");
		tempConf.setInitialConnections(3);
		tempConf.setMinimumSize(5);
		tempConf.setMaximumSize(5);
		tempConf.setUsepool(true);
		tempConf.setShowsql(true);
        tempConf.setTimeBetweenEvictionRunsMillis(36000);
        tempConf.setNumTestsPerEvictionRun(6);
        tempConf.setMinEvictableIdleTimeMilli(6000);
		SQLManager.startPool(tempConf);


	}

	@Override
	public void afterstart(BaseApplicationContext context) {
	}
}
