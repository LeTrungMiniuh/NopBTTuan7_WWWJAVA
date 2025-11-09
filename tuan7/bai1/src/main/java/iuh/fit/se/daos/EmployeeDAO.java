package iuh.fit.se.daos;

import iuh.fit.se.entities.Employee;

import java.util.List;

public interface EmployeeDAO {
    void save(Employee e);
    void update(Employee e);
    void deleteById(int id);
    Employee getById(int id);
    List<Employee> getAll();
}
