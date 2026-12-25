package com.example.Spring_Boot_1_Bean.Demo;


import java.util.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class EmployeeController {

	private List<Employee> empList=new ArrayList<>();
	
	@RequestMapping("/listingsss")
	public String listofEmp(Model model)
	{
		model.addAttribute("empList",empList);
		return "Employee-details";
	}
	
	@RequestMapping("/add-employeesss")
	public String AddEmployee(Model model)
	{
		Employee employee1=new Employee();
		model.addAttribute("employee",employee1);
		return "Employee-Add";
	}
	
	@RequestMapping("/save-empssss")
	public String saveEmployee(Model model,@ModelAttribute Employee employee)
	{
		empList.add(employee);
		return "redirect:/listingsss";
	}
	
	@RequestMapping("/deleteEmployee/{eid}")
	public String saveEmployee(@PathVariable int eid)
	{
		empList.removeIf(p->p.getEid()==eid);
		return "redirect:/listingsss";
	}
	
	
}
