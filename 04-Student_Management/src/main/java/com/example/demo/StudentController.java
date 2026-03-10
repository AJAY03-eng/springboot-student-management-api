package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("/student")
public class StudentController 
{
	@Autowired
	StudentRepository studentrepository;
    
	@PostMapping("/save")
	public ResponseEntity<Student> save(@RequestBody Student student)
	{
		Student savedStudent=studentrepository.save(student);
		ResponseEntity<Student> resp=new ResponseEntity<Student>(savedStudent,HttpStatus.ACCEPTED);
		return resp;
	}
	
	
	@GetMapping("/fetchall")
	public List<Student> fetchAll()
	{
		List<Student> all=studentrepository.findAll();
		return all;
	}
	
	@GetMapping("/fetchById/{id}")
	public ResponseEntity<Student> fetchById(@PathVariable int id)
	{
		Student fetchedStudent;
		
		if(id < 0) {
            throw new InvalidIdException("ID negative");
        }
		else
		{
			 fetchedStudent=studentrepository.findById(id).orElse(null);
		}
		
		
		ResponseEntity<Student >resp= new ResponseEntity<Student>(fetchedStudent,HttpStatus.OK);
		return resp;
	}
	
	
	@PutMapping("/update")
	public ResponseEntity<Student> update(@RequestBody Student student)
	{
		Student updatedStudent=studentrepository.save(student);
		return new ResponseEntity<Student>(updatedStudent,HttpStatus.OK);
	}
	
	
	
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteById(@PathVariable int id)
	{
		studentrepository.deleteById(id);
		return new ResponseEntity<String>("Product Deleted Successfully", HttpStatus.OK);
	}
	
	
	@DeleteMapping("/deleteAll")
	public void deleteAll()
	{
		studentrepository.deleteAll();
	}
}
