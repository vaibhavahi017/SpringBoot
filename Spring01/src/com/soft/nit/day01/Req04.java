package com.soft.nit.day01;

/* by using inheritance our classes will 
 * become frazile but if we compare wih composition it will be very less frazile
 * */

/* why we cannot change the return type while overriding*/
/* suppose take int to float and try this example redevelop*/


class Pro01{
	public int m1() {
		return 10;
	}
	
}

/* it is Possible to change the method functionaity of parent (pro01) class without invoking the parent class method or without modifiying the parent class method*/
class Pro02  extends Pro01{
	@Override
	public int m1() {
		int data=super.m1();
		return data * data;
	}
	
}

class User extends Pro02{
	public int result() {
		int value =super.m1();
		return value; 
	}
	
}
public class Req04 {
	public static void main(String[] args) {
		User user = new User();
		int result =user.result();
	System.out.println(result);

	}	

}
