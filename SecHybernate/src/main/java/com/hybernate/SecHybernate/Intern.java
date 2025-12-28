package com.hybernate.SecHybernate;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="intern")
public class Intern {
    
	@Id
	int roll_no;
	
	@Column
	String name;
	
	@Column
	int age;
	
	@Column
	int marks;
	
	public Intern() {
		
	}
	
	public Intern(int roll_no,String name,int age,int marks) {
		
		this.roll_no = roll_no;
		this.name = name;
		this.age = age;
		this.marks = marks;
	}

	public int getRoll_no() {
		return roll_no;
	}

	public void setRoll_no(int roll_no) {
		this.roll_no = roll_no;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public int getMarks() {
		return marks;
	}

	public void setMarks(int marks) {
		this.marks = marks;
	}

	@Override
	public int hashCode() {
		return Objects.hash(age, marks, name, roll_no);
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
		return age == other.age && marks == other.marks && Objects.equals(name, other.name) && roll_no == other.roll_no;
	}

	@Override
	public String toString() {
		return "Intern [roll_no=" + roll_no + ", name=" + name + ", age=" + age + ", marks=" + marks + "]";
	}
	
	
	
}
