package com.hybernate.project.ThirdHybernate;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="intern")
public class Intern {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column
	private String name;
	
	@Column
	private String course;
	
	@Column
	private String location;
	
	public Intern() {
		
	}
	
	
	
	public Intern(int id, String name, String course, String location) {
		super();
		this.id = id;
		this.name = name;
		this.course = course;
		this.location = location;
	}



	public Intern(String name, String course, String location) {
		super();
		this.name = name;
		this.course = course;
		this.location = location;
	}



	@Override
	public int hashCode() {
		return Objects.hash(course, id, location, name);
	}



	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Intern other = (Intern) obj;
		return Objects.equals(course, other.course) && id == other.id && Objects.equals(location, other.location)
				&& Objects.equals(name, other.name);
	}



	@Override
	public String toString() {
		return "Intern [id=" + id + ", name=" + name + ", course=" + course + ", location=" + location + "]";
	}



	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getCourse() {
		return course;
	}
	
	public void setCourse(String course) {
		this.course = course;
	}
	
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	
	
}
