package iuh.fit.se.runners;

import iuh.fit.se.entities.Employee;
import iuh.fit.se.repositories.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataRunner implements CommandLineRunner {

    private final EmployeeRepository repo;

    public DataRunner(EmployeeRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) {
        System.out.println("✅ Spring Data JPA Demo Running...");

        // Thêm nhân viên
        repo.save(new Employee(null, "John", "Manager"));
        repo.save(new Employee(null, "Alice", "Developer"));
        repo.save(new Employee(null, "Bob", "Developer"));
        repo.save(new Employee(null, "Marie", "Developer"));
        repo.save(new Employee(null, "David", "Developer"));
        repo.save(new Employee(null, "Nick", "Developer"));


        // In toàn bộ danh sách
        System.out.println("\n📋 Danh sách nhân viên:");
        repo.findAll().forEach(System.out::println);

        // Cập nhật
        Employee e = repo.findById(1).orElseThrow();
        e.setRole("Senior Manager");
        repo.save(e);

        // Xóa
        repo.deleteById(2);

        // In lại danh sách
        System.out.println("\n📋 Sau khi cập nhật:");
        repo.findAll().forEach(System.out::println);
    }
}
