package com.a2z.bean;

import java.util.Objects;

public class Student {
	
	private int id;
	private String name;
	private String email;
	private String course;
	
	public Student() {
		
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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}
	
	@Override
	public boolean equals(Object obj) {
		if(this == obj) {
			return true;
		}
		
		if(obj instanceof Student) {
			Student s = (Student)obj;
			
			return this.id == s.id && this.email.equals(s.email);		
		}
		
		return false;
	}
	
	@Override
	public int hashCode() {
		
		return Objects.hash(id,email);
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", email=" + email + ", course=" + course + "]";
	}
	

}
