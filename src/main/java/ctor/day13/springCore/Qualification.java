package ctor.day13.springCore;

import java.util.List;

public class Qualification {
	
	private String stream;
	private List<String> subject;
	private boolean intermidiate;
	
	static {
		System.out.println("Class Loading");
	}
	
	
	public Qualification() {
		super();
	}


	public String getStream() {
		return stream;
	}


	public void setStream(String stream) {
		this.stream = stream;
	}


	public List<String> getSubject() {
		return subject;
	}


	public void setSubject(List<String> subject) {
		this.subject = subject;
	}


	public boolean isIntermidiate() {
		return intermidiate;
	}


	public void setIntermidiate(boolean intermidiate) {
		this.intermidiate = intermidiate;
	}


	@Override
	public String toString() {
		return "Qualification [stream=" + stream + ", subject=" + subject + ", intermidiate=" + intermidiate + "]";
	}
	
	
	
	


}
