package com.spring.orm;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.spring.orm.Dao.StudentDao;
import com.spring.orm.entites.Student;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
       ApplicationContext context = new ClassPathXmlApplicationContext("confing.xml");
       StudentDao studentDao = context.getBean("studentDao",StudentDao.class);
//       Student student = new Student(301,"Ammar","Sakinaka");
//       int r = studentDao.insert(student);
//       System.out.println(" done " + r);
       
       BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
       
       boolean go = true;
       while(go)
       {
    	   System.out.println("PRESS 1 for add new student");
           System.out.println("PRESS 2 for get detail of single student");
           System.out.println("PRESS 3 for display all student");
           System.out.println("PRESS 4 for delete student");
           System.out.println("PRESS 5 for update student");
           System.out.println("PRESS 6 for exit");
           
           try {
        	   
        	   int input = Integer.parseInt(br.readLine());
        	   
//        	   if(input==1)
//        	   {
//        		   //add a new student
//        	   }else if(input==2)
//        	   {
//        		   //display all student
//        	   }
        	   
        	   
        	   switch (input) {
			case 1:
				//add a new student
				    System.out.println("Enter student id:");
				    int id = Integer.parseInt(br.readLine());

				    System.out.println("Enter student name:");
				    String name = br.readLine();

				    System.out.println("Enter student city:");
				    String city = br.readLine();

				    Student student = new Student(id, name, city);

				    int r = studentDao.insert(student);

				    System.out.println("Student added successfully with id: " + r);
				    System.out.println("------------------------------------------------");
				    
				break;
				
			case 2:
				//display all student
				System.out.println("Enter student Id");
				int sId = Integer.parseInt(br.readLine());
				Student s = studentDao.getStudent(sId);
				
				if(s==null)
				{
					System.out.println("Student not found");
				}else
				{
					System.out.println("ID " + s.getStudentId());
					System.out.println("Name " + s.getStudentName());
					System.out.println("City " + s.getStudentCity());
					
					System.out.println("------------------------------------------------");
				}
				
				break;
			
			case 3:
				//get datail of single student
				List<Student> student2 = studentDao.getAllStudent();
				
				if(student2.size()==0)
				{
					System.out.println("Student not found!");
					System.out.println("------------------------------------------------");
				}else
				{
					System.out.println("------Student List------");
					System.out.println("------------------------------------------------");
					for(Student s1 : student2)
					{
						System.out.println(
								"ID : " + s1.getStudentId() +
								" | Name : " + s1.getStudentName() +
								"| City : " + s1.getStudentCity()
								
								);
					}
					System.out.println("------------------------------------------");
				}
				
				break;
				
			case 4:
				//delete Student
				System.out.println("Enter student Id");
				int Did = Integer.parseInt(br.readLine());
				studentDao.deleteStudent(Did);
				
				System.out.println("Student delete Successfully (if exited )");
				
				System.out.println("----------------------------------------------");
				
				break;
				
			case 5:
				//Update Student
				System.out.println("Enter update student Id");
				int uid = Integer.parseInt(br.readLine());
				Student stu = studentDao.getStudent(uid);
				
				if(stu==null)
				{
					System.out.println("Student not found!");
					System.out.println("------------------------------------------");
				}else
				{
					System.out.println("Enter new Name");
					String newName = br.readLine();
					
					System.out.println("Enter new City");
					String newCity = br.readLine();
					
					stu.setStudentName(newName);
					stu.setStudentCity(newCity);
					
					studentDao.updateStudent(stu);
					System.out.println("Student update Successfully ");
					System.out.println("------------------------------------");
				}
				
				break;
				
			case 6:
				//Exit
				 go = false;
				break;

			default:
				break;
			}
        	   
        	   
			
		} catch (Exception e) {
			System.out.println("Invalid Input Try with another one !! ");
			System.out.println(e.getMessage());
		}
           
       }
       System.out.println("Thankyou using my application");
       System.out.println("See you soon");
       
    }
}
