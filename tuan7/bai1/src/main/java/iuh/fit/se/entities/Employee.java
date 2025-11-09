package iuh.fit.se.entities;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee {
    private int id;
    private String role;
    private String name;
}
