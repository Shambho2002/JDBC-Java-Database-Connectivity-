package org.SpringJdbc.dbconfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
@ComponentScan(basePackages = {"org.SpringJdbc"})
public class DBConfig {
	@Bean("dataSource")
	public DriverManagerDataSource getDataSource() {
		DriverManagerDataSource dataSource = new DriverManagerDataSource();
		dataSource.setUsername("Shambhu Sharma");
		dataSource.setPassword("Sh@mbhu26");
		dataSource.setUrl("jdbc:mysql://localhost:3306/springjdbc1");
		dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
		return dataSource;
	}
	
	@Bean("template")
	public JdbcTemplate getTemplate() {
		DriverManagerDataSource ds = this.getDataSource();
		JdbcTemplate template = new JdbcTemplate(ds);
		return template;
	}
}
