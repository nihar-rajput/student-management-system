package School;
import java.util.*;
public class Student_management {
	ArrayList<student> students = new ArrayList<>();
	Scanner scanner = new Scanner(System.in);
	public void add_student() {		
		
		System.out.println("enter Id for new student : ");
		int id = scanner.nextInt();
		System.out.println("enter Name for new student : ");
		String name = scanner.next();
		System.out.println("enter Score for new student : ");
		int marks = scanner.nextInt();
		
		student s = new student(id,name,marks);
		students.add(s);
		System.out.println("Student added successfully!");
	}
	
	public void display_students() {
		for(student num : students) {
			System.out.println(" id : "+num.id +"  Name : " +num.name+"  marks : "+num.marks );
		}
	}
	
	public void search_student_by_id() {
		int id = scanner.nextInt();
		boolean find = false;
		for(student num : students) {
			if(num.id == id) {
				System.out.println(" id : "+num.id +"Name : " +num.name+"marks : "+num.marks );
				find = true;
				break;
			}
		}
		if(!find) System.out.println("Student does'nt exist!");
	}
	public void search_student_by_name() {
		String name = scanner.next();
		boolean find = false;
		for(student num : students) {
			if(num.name.equals(name)) {
				System.out.println(" id : "+num.id +"Name : " +num.name+"marks : "+num.marks );
				find = true;
				break;
			}
		}
		if(!find) System.out.println("Student does'nt exist!");
	}
	
	public void remove_student_by_name() {
		String name = scanner.next();
		boolean find = false;
		for(student num : students) {
			if(num.name.equals(name)) {
				students.remove(num);
				System.out.println("Student removed Successfully!");
				find = true;
				break;
			}
		}
		if(!find) System.out.println("Student does'nt exist!");
		
	}
	
	public void remove_student_by_id() {
		int id = scanner.nextInt();
		boolean find = false;
		for(student num : students) {
			if(num.id == id) {
				students.remove(num);
				System.out.println("Student removed Successfully!");
				find = true;
				break;
			}
		}
		if(!find) System.out.println("Student does'nt exist!");
		
	}
	
	
	

	public static void main(String[] args) {
		int input = 0;
		Student_management sm = new Student_management();
		
		
		System.out.println("-------------------Welcome-------------------");
		while(true) {
			System.out.println("0  : Enter 0 to exit");
			System.out.println("1  : Enter 1 add new Student");
			System.out.println("2  : Enter 2 to search element by id");
			System.out.println("3  : Enter 3 to search element by name");
			System.out.println("4  : Enter 4 to remove element by id");
			System.out.println("5  : Enter 5 to remove element by Name");
			System.out.println("6  : Enter 6 to display all students");
			
			
			input = sm.scanner.nextInt();
			switch(input) {
			case 0: System.out.println("---------------Exit successfully-----------------"); 
				return;
			case 1:sm.add_student();
			break;
			case 2:sm.search_student_by_id();
			break;
			case 3:sm.search_student_by_name();
			break;
			case 4:sm.remove_student_by_id();
			break;
			case 5:sm.remove_student_by_name();
			break;
			case 6:sm.display_students();
			}
		}
		
		
		
		

	}

}
