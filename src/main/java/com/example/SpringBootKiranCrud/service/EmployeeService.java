package com.example.SpringBootKiranCrud.service;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.SpringBootKiranCrud.Entity.Employee;
import com.example.SpringBootKiranCrud.Repository.EmployeeRepository;

@Service
public class EmployeeService {
	@Autowired
	EmployeeRepository emprepo;

	//	
	//	public Employee Insert(Employee emp ) {
	//		return emprepo.save(emp);  // for single data 

	public List<Employee> Insert(List<Employee> emp ) {
		return emprepo.saveAll(emp);
	}
	public List<Employee> Fetch(){
		return emprepo.findAll();

	}

	public Employee fetchById(int id) {
		Optional<Employee> op=emprepo.findById(id);
		if(op.isPresent()) {
			return op.get();
		}
		else {
			return null;
		}
	}

	public String deleteById(int id) {

		if(emprepo.existsById(id)) {
			emprepo.deleteById(id);
			return "Data Deleted Successfully";
		}
		else {
			return "ID Not Found";
		}
	}

		public Employee updateById(int id, Employee emp) {
			Employee oldEmployee = emprepo.findById(id).orElse(null);
			if (oldEmployee != null) {

				oldEmployee.setName(emp.getName());
				oldEmployee.setSal(emp.getSal());
				return emprepo.save(oldEmployee);
			}

			return null;
		}

		public List<Employee> fetchBysalGreaterThan(double salary){
			return emprepo.findBysalGreaterThan(salary);
		}
		
		public List<Employee> findByageAndrole(int age, String role){
			return emprepo.findByageAndrole(age, role);
		}
	}

