package smsprj.sms;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class Studentregistration {
	
	static private HashMap<Integer, Student> sms=new HashMap<Integer, Student>();
	static Scanner sc=new Scanner(System.in);
	void addStudent() {
	
		
		System.out.println("Enter Student Details");
		System.out.println("Enter Department Id");
		
		System.out.println("Enter Student Id");
		
		int id=sc.nextInt();
		
		System.out.println("Enter Student Name");
		String name=sc.next();
		
		System.out.println("Enter Student Usn");
		String usn=sc.next();
		
		System.out.println("Enter Student Sem");
		int sem=sc.nextInt();
		
		System.out.println("Enter Student Email");
		String email=sc.next();
		
		System.out.println("Enter Student Contact");
		long contact=sc.nextLong();
		
		System.out.println("Enter Department Details");
		System.out.println("Enter Dept Id");
		int deId=sc.nextInt();
		
		System.out.println("Enter Department Name");
		String deptName=sc.next();
		
		Dept dpt=new Dept(deId, deptName);
		Student std=new Student(id, name, usn, sem, email,contact, dpt);
		if(!sms.containsKey(id))
			sms.put(id, std);
		else
			System.out.println("Student Already Registered");
		
	}
void removestudent(int stdId)
{
	if(sms.containsKey(stdId))
	{
		
	}
	else
		System.out.println("No Student by that Id");
}
	Student searchStd(int stdId)
	{
		return sms.get(stdId);
	}
	void printStd()
	{
		System.out.println(sms);
	}
	List<Student> searchByDept(String dept)
	{
		List<Student> l=new ArrayList<Student>();
		for(Student  st:sms.values())
		{
			if(st.getStdDept().getDeptName().equalsIgnoreCase(dept))
					l.add(st);
					
		}
		return l;
		
	}
	public static void main(String[] args) {
		Studentregistration s=new Studentregistration();
		Scanner in=new Scanner(System.in);
		while(true)
		{
			System.out.println("\n1 Add Student");
			System.out.println("2 Remove Student By Id");
			System.out.println("3 Search Student By Id");
			System.out.println("4 print Student");
			System.out.println("5 Search By Dept");
			System.out.println("6 Exit ");
			System.out.println("Enter Your choice");
			int ch=sc.nextInt();
			sc.nextLine();
			switch(ch)
			{
			case 1:
			{
				s.addStudent();
				break;
			}
			case 2:
			{
				System.out.println("Enter the Student Id");
				int  id=sc.nextInt();
				s.removestudent(id);
				break;
			}
			case 3:
			{
				System.out.println("Enter a Student Id to be search");
				int id=sc.nextInt();
				Student std=s.searchStd(id);
				if(std!=null)
				{
					System.out.println(std);
				}
				else
					System.out.println("No student found");
				break;
			}
			case 4:
			{
				s.printStd();
				break;
			}
			case 5:
			{
				System.out.println("Enter the Department");
				String name=in.nextLine();
				List<Student> lst=s.searchByDept(name);
				for(Student std:lst)
				{
					System.out.println(std);
				}
				break;
			}
			case 6:
			{
				System.out.println("Do you want to exit");
				System.exit(0);
				break;
			}
			}
		}
	}

}
