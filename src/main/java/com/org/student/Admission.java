package com.org.student;

import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;



@Entity
public class Admission {
	
	private int id;
	private int eamcetrank;
	private String studentname;
	private String email;
	
	public Admission() {
		
	}
	
	public Admission(int id, int eamcetrank, String studentname, String email) {
		
		this.id = id;
		this.eamcetrank = eamcetrank;
		this.studentname = studentname;
		this.email = email;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getEamcetrank() {
		return eamcetrank;
	}

	public void setEamcetrank(int eamcetrank) {
		this.eamcetrank = eamcetrank;
	}

	public String getStudentname() {
		return studentname;
	}

	public void setStudentname(String studentname) {
		this.studentname = studentname;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return "Admission [id=" + id + ", eamcetrank=" + eamcetrank + ", studentname=" + studentname + ", email="
				+ email + "]";
	}
	
	
	
	
	
	
	

}
