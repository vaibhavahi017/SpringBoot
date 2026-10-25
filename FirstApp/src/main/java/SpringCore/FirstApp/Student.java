package SpringCore.FirstApp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Student {
	private int id;
	private String name;
	
	
	
	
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
	
	public void display() {
		System.out.println("Student id :"+id);
		System.out.println("Student name :"+name);
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + "]";
	}
	
	public static void main(String[] args) {
		ApplicationContext context =new  ClassPathXmlApplicationContext("SpringCore/FirstApp/application-context.xml");
		
	Student bean1	=context.getBean("student01",Student.class);
	System.out.println("Student 1 Data :"+bean1);
	
	bean1.display();
	
	System.out.println();
	
	Student bean2=context.getBean("student02",Student.class);
	System.out.println("Student 2 Data :"+bean2);
	bean2.display();
	
	System.out.println();
	
    Student bean3= context.getBean("student03",Student.class);
    System.out.println("Student 3 Data :"+bean3);
    bean3.display();
	
	}

}
