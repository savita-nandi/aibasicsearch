package com.tigerdatademo.tigerdatatest.model;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="winedocs_tsv")
public class Winedocs_tsv {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private UUID id;

	private String description;
	private String title;
	
	/*Textsearch vector*/
	@Column(columnDefinition = "tsvector")
	private String desctitle ;
	
	
	public Winedocs_tsv() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public Winedocs_tsv(UUID id, String description, String title, String desctitle) {
		super();
		this.id = id;
		this.description = description;
		this.title = title;
		this.desctitle = desctitle;		
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDesctitle() {
		return desctitle;
	}

	public void setDesctitle(String desctitle) {
		this.desctitle = desctitle;
	}

		
}
