package iuh.fit.se.daos.impl;

import iuh.fit.se.daos.EmployeeDAO;
import iuh.fit.se.entities.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EmployeeRepository implements EmployeeDAO {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public void save(Employee e) {
        String sql = "INSERT INTO employee(name, role) VALUES (?, ?)";
        jdbcTemplate.update(sql, e.getName(), e.getRole());
    }

    @Override
    public void update(Employee e) {
        String sql = "UPDATE employee SET name=?, role=? WHERE id=?";
        jdbcTemplate.update(sql, e.getName(), e.getRole(), e.getId());
    }

    @Override
    public void deleteById(int id) {
        String sql = "DELETE FROM employee WHERE id=?";
        jdbcTemplate.update(sql, id);
    }

    @Override
    public Employee getById(int id) {
        String sql = "SELECT * FROM employee WHERE id=?";
        return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Employee.class), id);
    }

    @Override
    public List<Employee> getAll() {
        String sql = "SELECT * FROM employee";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Employee.class));
    }
}
