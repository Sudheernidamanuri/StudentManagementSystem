package com.org.student;

import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController

public class StudentController {

	private StudentService studentService;

	public StudentController(StudentService studentService) {
		super();
		this.studentService = studentService;
	}
	
	// GET Mapping
	@GetMapping("/admissions")
	public List<Admission> getAllDetails(){
		return studentService.getAllDetails();
	}
	
	//POST Mapping
	@PostMapping("/admissionDetails")
	public String studentDetails(@RequestBody Admission admission) {
		
		return studentService.studentDetails(admission);
	}
	
	//PATCH Mapping
	@PatchMapping("/updateEmailID")
	public String updateEmail(@RequestBody StudentDetailsCorrection request) {
	    return studentService.updateEmail(request.getId(), request.getEmail());
	}
	
	//PUT Mapping
	@PutMapping("/updateAdmission/{id}")
	public String updateDetails(@PathVariable int id,@RequestBody Admission admission) {
		
		return studentService.updateDetails(id, admission);
	}
	
	//DELETE Mapping
	@DeleteMapping("/deleteAdmission/{id}")
	public String deleteAdmission(@PathVariable int id) {
		
		return studentService.deleteAdmission(id);
	}

}
