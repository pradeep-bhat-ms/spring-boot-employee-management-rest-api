package com.example.SpringBootKiranCrud.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.SpringBootKiranCrud.Entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
	List<Employee> findBysalGreaterThan(double sal);
	
	// custom quries
	@Query("select e from Employee e where e.age>:age And e.role=:role ")
	List<Employee> findByageAndrole(@Param("age") int age, @Param("role") String role);

}
