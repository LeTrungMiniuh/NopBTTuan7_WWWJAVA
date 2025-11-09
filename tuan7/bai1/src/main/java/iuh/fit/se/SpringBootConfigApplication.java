package iuh.fit.se;

import iuh.fit.se.daos.impl.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class SpringBootConfigApplication implements CommandLineRunner{
    @Autowired
    private EmployeeRepository repository;

    public static void main(String[] args) {
        SpringApplication.run(SpringBootConfigApplication.class, args);
    }

    @Override
    public void run(String... args) {
//        System.out.println("✅ Spring Boot JDBC Demo running...");

        // Lấy danh sách
//        System.out.println("\n📋 Danh sách nhân viên:");
//        repository.getAll().forEach(System.out::println);
    }
}
