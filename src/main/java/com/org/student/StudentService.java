package com.org.student;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class StudentService {
    // temporary database
	Map<Integer,Admission> admissions=new HashMap<>();
	
	// GET
	public List<Admission> getAllDetails(){
		
		List<Admission> getAllDetail=new ArrayList<>();
		
		for(Admission x:admissions.values()) {
			getAllDetail.add(x);
		}
		return getAllDetail;
	}
	
	//POST
	public String studentDetails(Admission admission) {
		
		admissions.put(admission.getId(), admission);
		
		return "The Admission of "+admission.getStudentname()+" has been successfully accepted";
	}
	
	//PATCH
	public String updateEmail(int id, String newEmail) {
	    Admission existingAdmission = admissions.get(id);
	    if(existingAdmission != null) {
	        existingAdmission.setEmail(newEmail);
	        return "The previous email has been updated";
	    }
	    return "No such admission found";
	}
	//PUT
	public String updateDetails(int id,Admission admission) {
		
		if(admissions.containsKey(id)) {
			
			admission.setId(id);
			admissions.put(id, admission);
			
			return "Admission Details Updated Successfully";
		}
		
		return "No Such Admission Found";
		
	}
	//DELETE
	public String deleteAdmission(int id) {
		
		if(admissions.containsKey(id)) {
			
			admissions.remove(id);
			
			return "Admission deleted Successfully";
		}
		
		return "No Admission found to delete";
	}
	

}
