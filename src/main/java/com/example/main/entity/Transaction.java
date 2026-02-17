package com.example.main.entity;

import java.util.Date;
import org.hibernate.annotations.CreationTimestamp;
import com.example.main.enums.TransactionType;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table
public class Transaction 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
	
	@Column
	@CreationTimestamp
	Date transactionDate;
	
	@Column
	Date dueDate;
	
	@Column
	@Enumerated(value =  EnumType.STRING)
	TransactionType transactionType;
	
	@JsonBackReference
	@JoinColumn
	@ManyToOne
	Card labraryCard;
	
	@JsonBackReference
	@JoinColumn
	@ManyToOne
	Book book;
}
