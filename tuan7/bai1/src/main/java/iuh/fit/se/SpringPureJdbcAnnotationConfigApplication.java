package iuh.fit.se;

import iuh.fit.se.daos.EmployeeDAO;
import iuh.fit.se.daos.impl.EmployeeDAOImpl;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import javax.sql.DataSource;
import java.sql.SQLException;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class SpringPureJdbcAnnotationConfigApplication {
    public static void main(String[] args) throws SQLException {
        SpringApplication.run(SpringPureJdbcAnnotationConfigApplication.class, args);

        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        DataSource dataSource = context.getBean("dataSource", DataSource.class);
        System.out.println("✅ Connection successful: " + dataSource.getConnection());
        EmployeeDAO dao = new EmployeeDAOImpl(dataSource);
        dao.getAll().forEach(System.out::println);
        context.close();
    }

}
