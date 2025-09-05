package com.Employee.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Employee.Entity.Employee;
import com.Employee.Repositary.EmpRepositary;

@Service
public class EmpService {
	
	@Autowired
	private EmpRepositary repo;
	
	public void saveData(Employee emp)
	{
		repo.save(emp);
	}
	
	public Employee getData(Integer id)
	{
		return repo.findById(id).orElse(null);
	}
	
	public void updateEmp(Employee obj)
	{
		Employee emp= repo.findById(obj.getId()).orElse(null);
		emp.setFname(obj.getFname());
		emp.setMname(obj.getMname());
		emp.setLname(obj.getLname());
		emp.setAge(obj.getAge());
		emp.setmNum(obj.getmNum());
		
		repo.save(emp);
		
	}
	
	public void deleteEmp(Integer id)
	{
		repo.deleteById(id);
	}
	
	public List<Employee> getAllData()
	{
		List<Employee> obj = new ArrayList<Employee>();
		repo.findAll().forEach(data1 -> obj.add(data1));
		
		return obj;
	}

}
