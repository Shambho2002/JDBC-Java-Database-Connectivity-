package org.SpringJDBC.dbconfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
@ComponentScan(basePackages = {"org.SpringJDBC"})
public class DBConfig {
	@Bean(name = "dataSource")
	public DriverManagerDataSource getDataSource() {
		DriverManagerDataSource dataSource = new DriverManagerDataSource();
		dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
		dataSource.setUsername("Shambhu Sharma");
		dataSource.setPassword("Sh@mbhu26");
		dataSource.setUrl("jdbc:mysql://localhost:3306/springjdbc1");
		
		return dataSource;
	}
	
	@Bean(name = "template")
	public JdbcTemplate getTemplate() {
//		DataSource d = this.getDataSource();
//		JdbcTemplate t = new JdbcTemplate(d);
		return new JdbcTemplate(this.getDataSource());
	}
}
