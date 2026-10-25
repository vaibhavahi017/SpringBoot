package com.soft.nit.day01;

//By  using inheritance my classes security terms will effect


class NaukariAppInternals{
	public boolean isHiring() {
		return false;
	}
	public String uploadResume(String file) {
		return"resume updated and uploaded";
	}
	public String currentAppliedMail() {
		return"currentCompany@123gamil.com";
	}
	public String hrHeadContact() {
		if(isHiring()) {
			return"mail id or number";
			
		}else {
			return"No calls yet";   
		}
		
	}
}

class NaukariAppUser extends NaukariAppInternals{
	
	//reusing it declare Attribute of one class to another class
	NaukariAppInternals funtionality; //provide the security through composition
	public String application() {
	return	funtionality.uploadResume("resume");
	}
	
/*	@Override
	public String uploadResume(String file) {
		return "Your resume";
	}
	@Override
	public String currentAppliedMail() {
		return"Your Applied Company";
	}
	@Override
	public boolean isHiring() {
		return true;
	}
	@Override
	public String hrHeadContact() {
		if(isHiring()) {
			return"mail id or number";
			
		}else {
			return"No calls yet";   
		}
		
    }*/
}
public class Program03 {
	public static void main(String[] args) {
		NaukariAppUser user =new NaukariAppUser();
		System.out.println(user.uploadResume("resume"));
		System.out.println(user.hrHeadContact() );
	}

}
