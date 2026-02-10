package com.spring.orm.Dao;


import java.util.List;

import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.transaction.annotation.Transactional;

import com.spring.orm.entites.Student;

public class StudentDao {
	
	HibernateTemplate hibernateTemplate ;
	
	//Save Student
	@Transactional
	public int insert(Student student)
	{
		//Insert
		Integer i =(Integer) this.hibernateTemplate.save(student);
		
		return i;
		
	}
	
	//get the single data(object)
	public Student getStudent(int studentId)
	{
		Student student = this.hibernateTemplate.get(Student.class,studentId);
		return student;
	}
	
	//get the students(all rows)
	public List<Student> getAllStudent()
	{
		List<Student> student = this.hibernateTemplate.loadAll(Student.class);
		return student;
	}
	
	//Deleting the data
	@Transactional
	public void deleteStudent(int studentId)
	{
		Student student = this.hibernateTemplate.get(Student.class,studentId);
		this.hibernateTemplate.delete(student);
		
	}
	
	//Updating data....
	@Transactional
	public void updateStudent(Student student)
	{
		this.hibernateTemplate.update(student);
	}

	public HibernateTemplate getHibernateTemplate() {
		return hibernateTemplate;
	}

	public void setHibernateTemplate(HibernateTemplate hibernateTemplate) {
		this.hibernateTemplate = hibernateTemplate;
	}
	
	

}
