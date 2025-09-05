package com.Employee.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.Employee.Entity.Employee;
import com.Employee.Service.EmpService;

import ch.qos.logback.core.model.Model;

@Controller
public class EmpController {
	
	@Autowired
	private EmpService ser;
	
	@RequestMapping("/First")
	public String run()
	{
		System.out.println("Inside Controller...");
		
		return"First";
	}
	
	@RequestMapping("/addEmployee")
	public String createEmployee()
	{
		return"CreateEmp";
	}
	
	@RequestMapping("/viewEmployee")
	public String getEmployee()
	{
		return"GetEmp";
	}
	
	@RequestMapping("/updateEmployee")
	public String updateEmployee()
	{
		return"UpdateEmp";
	}
	
	@RequestMapping("/deleteEmployee")
	public String deleteEmployee()
	{
		return"DeleteEmp";
	}
	
	
	
	@RequestMapping("/SaveEmp")
	public String saveEmployee(Employee emp)
	{
		ser.saveData(emp);
		return"Success";
	}
	
	@RequestMapping("/getID")
	public ModelAndView getEmployeeById(Integer id)
	{
		    Employee emp = ser.getData(id);
		    
		    ModelAndView mv = new ModelAndView();
		    mv.addObject("obj",emp);
		    mv.setViewName("Display");
		    
		    return mv;
	}
	@RequestMapping("/updateEmp")
	public String updateEmp(Employee obj)
	{
		ser.updateEmp(obj);
		return"Success";
		
	}
	
	@RequestMapping("/DeleteID")
	public String deleteEmp(Integer id)
	{
	
		ser.deleteEmp(id);
		return"Success";
		
	}
	
	@RequestMapping("/viewAllEmployees")
	public ModelAndView getAllEmployee()
	{
	List<Employee> emp	= ser.getAllData();
	ModelAndView mv = new ModelAndView();
	mv.addObject("yes", emp);
	mv.setViewName("AllEmp");
		return mv;
	}
	
	
	
	

}
