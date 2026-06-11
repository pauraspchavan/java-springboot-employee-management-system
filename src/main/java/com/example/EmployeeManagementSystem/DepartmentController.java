package com.example.EmployeeManagementSystem;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/departments")
public class DepartmentController {
	@Autowired
	public DepartmentService departmentService;
	
	@GetMapping
	public String getAllEmployee(Model model) {
		List<Department> departments = departmentService.getAllDepartment();
		model.addAttribute("departments", departments);
		return "department_list";
	}
	
	@GetMapping("/add")
	public String showAddDepartmentForm(Model model) {
		model.addAttribute("department",new Department());
//		model.addAttribute("departments",departmentService.getAllDepartment());
		return "department_form";
	}
	
	@GetMapping("/edit/{id}")
	public String showEditDepartmentForm(@PathVariable Long id, Model model) {
		Optional<Department> department= departmentService.getDepartmentById(id);
		if(department.isPresent()) {
			model.addAttribute("department", department.get());
			return "department_form";
		}else {
			return "redirect:/departments";
		}
	}
	
	@PostMapping("/save")
	public String saveDepartment(@ModelAttribute("department") Department department){
		departmentService.saveDepartment(department);
		return "redirect:/departments";
	}
	
	@GetMapping("/delete/{id}")
	public String deleteDepartment(@PathVariable Long id) {
		departmentService.deleteDepartment(id);
		return "redirect:/departments";
	}
}
