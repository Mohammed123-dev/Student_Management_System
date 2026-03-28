package com.sms.client;

import java.util.Scanner;

import com.sms.dao.impl.StudentDaoImpl;
import com.sms.model.Student;

public class StudentClient {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		StudentDaoImpl daoImpl = new StudentDaoImpl();
		while (true) {
			System.out.println("==============================================================");
			System.out.println("                    1)AddStudent                              ");
			System.out.println("                    2)ViewAllStudents                              ");
			System.out.println("                    3)viewStudent                              ");
			System.out.println("                    4)updateStudent                              ");
			System.out.println("                    5)DeleteStudent                            ");
			System.out.println("                    6)Exit                              ");

			System.out.println("==============================================================");
			System.out.println("Enter the choice");
			int choice = sc.nextInt();
			switch (choice) {
			case 1:
				daoImpl.addStudents();
				break;
			case 2:
				Student[] viewAllStudents = daoImpl.viewAllStudents();
				int k = 0;
				if (viewAllStudents != null) {
					for (Student st : viewAllStudents) {
						if (st != null) {
							System.out.println(st.getSno() + "\t" + st.getSname() + "\t" + st.getSadd() + "\t" + st.getEmail());
						} else {
							k++;
						}
					} // end of for
				} // end of if
				else {
					System.out.println("Records Not Exist");
				}
				if (k == 1)
					System.out.println("Records Not Exist");

				break;
			case 3:
				System.out.println("Enter Student Number : ");
				int sno = sc.nextInt();
				Student s = daoImpl.viewstudent(sno);   
				if (s != null)
					System.out.println(s.getSno() + "\t" + s.getSname() + "\t" + s.getSadd() + "\t" + s.getEmail());

				else
					System.out.println("Student Record not found");

				break;

			case 4:
				System.out.println("Enter Student Number : ");

				daoImpl.updateStudent(sc.nextInt());
				break;
			case 5:
				System.out.println("Enter Student Number : ");
				daoImpl.deleteStudent(sc.nextInt());
				break;

			case 6:
				System.out.println("Thx for using this app");
				System.exit(0);
			default:
				System.out.println("Choose 1 to 4 between");

			}// end of switch

		} // end of while
	}

}
