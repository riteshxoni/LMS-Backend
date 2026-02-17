package com.example.main.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table
public class Student 
{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
	
	@Column
	String name;
	
	@Column
	String email;
	
	@Column
	String mobile;
	
	@Column
	String dept;
	
	@Column
	String semester;
	
	@Column
	String gender;
	
	@Column
	String dob;
	
	@JsonManagedReference
	@OneToOne(mappedBy = "student", cascade = CascadeType.ALL)
	Card libraryCard;
}
