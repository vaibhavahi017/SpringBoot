package ctor.day13.springCore;

public class Student {
	
	private String name;
	private int id;
	private String address;
	private float marks;
	
	private Qualification qualification;
	
	private Resume resume;
	
	

	public Student() {
		
	}



	public Student(Resume resume) {
		
		this.resume = resume;
	}



	public Student(Qualification qualification, Resume resume) {
		super();
		this.qualification = qualification;
		this.resume = resume;
	}



	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	public int getId() {
		return id;
	}



	public void setId(int id) {
		this.id = id;
	}



	public String getAddress() {
		return address;
	}



	public void setAddress(String address) {
		this.address = address;
	}



	public float getMarks() {
		return marks;
	}



	public void setMarks(float marks) {
		this.marks = marks;
	}



	public Qualification getQualification() {
		return qualification;
	}



	public void setQualification(Qualification qualification) {
		this.qualification = qualification;
	}



	public Resume getResume() {
		return resume;
	}



	public void setResume(Resume resume) {
		this.resume = resume;
	}



	@Override
	public String toString() {
		return "Student [name=" + name + ", id=" + id + ", address=" + address + ", marks=" + marks + ", qualification="
				+ qualification + ", resume=" + resume + "]";
	}
	
	
	
	
	

}
