package com.example.main.entity;

import java.util.Date;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.example.main.enums.CardStatus;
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
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table
public class Card 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
	
	@Column
	@Enumerated(value = EnumType.STRING)
	CardStatus status;
	
	@Column
	@CreationTimestamp
	Date createdDate;
	
	@Column
	String expiryDate;
	
	@Column
	@UpdateTimestamp
	Date updatedDate;
	
	@JsonBackReference
	@JoinColumn
	@OneToOne
	Student student;
	
	@JsonManagedReference
	@OneToMany(mappedBy = "card")
	List<Book> books;
	
	@JsonManagedReference
	@OneToMany(mappedBy = "card")
	List<Transaction> transactions;
}
