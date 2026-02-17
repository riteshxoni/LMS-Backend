package com.example.main.entity;

import java.util.List;

import com.example.main.enums.Category;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table
public class Book 
{	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
	@Column
	String title;
	@Column
	String publisher;
	@Column
	String publishedDate;
	@Column
	int pages;
	@Column
	boolean availability;
	@Column
	@Enumerated(value = EnumType.STRING)
	Category category;
	@Column
	String rackNo;
	
	
	@JsonBackReference
	@JoinColumn
	@ManyToOne
	Card libraryCard;
	
	@JsonManagedReference
	@OneToMany(mappedBy = "book")
	List<Transaction> transactions;
}
