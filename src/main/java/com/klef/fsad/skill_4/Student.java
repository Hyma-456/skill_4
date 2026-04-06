package com.klef.fsad.skill_4;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
//@Component
public class Student {
	//@Value("31990")
	int sid;
	//@Value("Hyma")
	String name;
	//@Value("Operating System")
	String course;
     //@Value("2026")
	int year;
	
	public Student() {
    }
	
	public Student(int sid, String name, String course, int year) {
		super();
		this.sid = sid;
		this.name = name;
		this.course = course;
		this.year = year;
	}
	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		this.sid = sid;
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
	public int getYear() {
		return year;
	}
	public void setYear(int year) {
		this.year = year;
	}
	@Override
	public String toString() {
		return "Student [sid=" + sid + ", name=" + name + ", course=" + course + ", year=" + year + "]";
	}
	
	
	
	

}