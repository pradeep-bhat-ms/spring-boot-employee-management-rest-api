package com.example.SpringBootKiranCrud.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.SpringBootKiranCrud.Entity.Employee;
import com.example.SpringBootKiranCrud.service.EmployeeService;

@RestController
public class EmployeeController{
	
	@Autowired
	EmployeeService service;	
	
//	@PostMapping("/save")
//	public String insert(@RequestBody Employee emp) { // for single value
		
		@PostMapping("/save")
		public List<Employee> insert(@RequestBody List<Employee>  emp) {// for multiple value
			return service.Insert(emp);//  it will print in post man also
	}
		@GetMapping("/get")
		public List<Employee> fetch(@RequestBody List<Employee> emp) {
			return service.Fetch();	
		}
		
		@GetMapping("/fetch/{id}")
		public Employee fetchbyid (@PathVariable int id) {
			return service.fetchById(id);
			
		}
		
		@DeleteMapping("/delete/{id}")
		public String delete(@PathVariable int id) {
		    return service.deleteById(id);
		}
		@PutMapping("/update/{id}")
	    public Employee update(@PathVariable int id, @RequestBody Employee emp) {
	        return service.updateById(id, emp);
	    }
		@GetMapping("/find/{sal}")
		public List<Employee> findBySal(@PathVariable double sal){
			return service.fetchBysalGreaterThan(0);
		}
		@GetMapping("findAr")
		public List<Employee> findByageAndrole(@RequestParam int age, @RequestParam String role){
			return service.findByageAndrole(age, role);
		}
	}

