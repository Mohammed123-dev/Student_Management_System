package com.sms.dao.impl;

import java.util.Scanner;

import com.sms.dao.StudentDao;
import com.sms.model.Student;

public class StudentDaoImpl implements StudentDao {

	Scanner sc = new Scanner(System.in);

	Student addStudentsInfo[] = null;

	@Override
	public void addStudents() {
		// TODO Auto-generated method stub
		System.out.println("Enter the Student size");
		int size = sc.nextInt();
		addStudentsInfo = new Student[size];
		for (int i = 0; i < size; ++i) {
			System.out.println("Enter the Student Number");
			int sno = sc.nextInt();
			System.out.println("Enter the Student name");
			String sname = sc.next();
			System.out.println("Enter the Student Address");
			String sadd = sc.next();
			System.out.println("Enter the Student Email");
			String email = sc.next();
			Student stu = new Student(sno, sname, sadd, email);

			addStudentsInfo[i] = stu;
			System.out.println("Student Record added successfully");

		}

	}

	@Override
	public Student[] viewAllStudents() {
		// TODO Auto-generated method stub
		return addStudentsInfo;
	}

	@Override
	public Student viewstudent(int sno) {
		// TODO Auto-generated method stub
		if (addStudentsInfo != null) {
			for (Student st : addStudentsInfo) {
				if (st.getSno() == sno) {
					return st;
				}
			}
		} // end of if
		return null;
	}

	@Override
	public void updateStudent(int sno) {
		// TODO Auto-generated method stub
int k=0;
		if (addStudentsInfo != null) {
			for (Student st : addStudentsInfo) {
				if (st.getSno() == sno) {
++k;
					System.out.println("Do you want update 1) Student Name 2)Student Email");

					System.out.println("Enter the choice");
					int choice = sc.nextInt();
					switch (choice) {

					case 1:
						System.out.println("Enter Student name");
						String sname = sc.next();
						st.setSname(sname);
						System.out.println("Student name is updated");
						break;
					case 2:
						System.out.println("Enter Student Email");
						String email = sc.next();
						st.setEmail(email);
						System.out.println("Student Email is updated");
						break;
					default:
						System.out.println("Choose 1 to 2 between");
					}// end of switch

				}//end of if
			}//end of for loop
		} // end of if
		else {
			System.out.println("Records not exist");
		}

		if(k==0)
			System.out.println("Record is not exist");
		
		
	}

	@Override
	public void deleteStudent(int sno) {
		// TODO Auto-generated method stub
		int k = 0;
		if (addStudentsInfo != null) {
			for (Student st : addStudentsInfo) {
				if (st.getSno() == sno) {
					addStudentsInfo[k] = null;
					System.out.println("Student Record deleted Successfully");
					break;
				}else
				{
					k++;
				}
			}
		} // end of if

	}

}
