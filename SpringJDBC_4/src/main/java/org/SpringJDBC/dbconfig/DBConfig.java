package org.SpringJDBC.dbconfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
@ComponentScan(basePackages = {"org.SpringJDBC"})
public class DBConfig {
	
	@Bean(name = "template")
	public JdbcTemplate getTemplate() {
//		DriverManager d = this.getDataSource();
//		JdbcTemplate t = new JdbcTemplate(d);
		DriverManagerDataSource dataSource = new DriverManagerDataSource();
		dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
		dataSource.setUrl("jdbc:mysql://localhost:3306/springjdbc1");
		dataSource.setUsername("Shambhu Sharma");
		dataSource.setPassword("Sh@mbhu26");
		
		return new JdbcTemplate(dataSource);
	}
}
