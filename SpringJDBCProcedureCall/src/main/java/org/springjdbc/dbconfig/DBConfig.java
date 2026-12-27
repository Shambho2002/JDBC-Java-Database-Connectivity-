package org.springjdbc.dbconfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
@ComponentScan(basePackages = {"org.springjdbc"})
public class DBConfig {
	@Bean("dataSource")
	public DriverManagerDataSource getDataSource() {
		DriverManagerDataSource dataSource = new DriverManagerDataSource();
		dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
		dataSource.setUrl("jdbc:mysql://localhost:3306/springjdbc1");
		dataSource.setUsername("Shambhu Sharma");
		dataSource.setPassword("Sh@mbhu26");
		return dataSource;
	}
	
	@Bean("template")
	public JdbcTemplate getTemplate() {
		return new JdbcTemplate(this.getDataSource());
	}
	
	@Bean("simplecall")
	public SimpleJdbcCall getJdbcCall() {
		return new SimpleJdbcCall(this.getTemplate());
	}
}
