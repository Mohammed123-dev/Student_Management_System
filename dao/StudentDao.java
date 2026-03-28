package com.sms.dao;

import com.sms.model.Student;

public interface StudentDao {
	public void addStudents();

	Student[] viewAllStudents();

	Student viewstudent(int sno);

	void updateStudent(int sno);

	void deleteStudent(int sno);
}
