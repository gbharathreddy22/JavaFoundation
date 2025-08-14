package com.dev.stringreferencedatatype;

public class UserRegistration {
	
	private String userName;
	private String email;
	private String password;
	
	public UserRegistration(String userName,String email, String password) {
		this.userName=userName;
		this.email=email;
		this.password=password;
	}
	
	public boolean validateName() {
		if (this.userName.contains(" ")) {
			return true;
		}
		else {
			return false;
		}
	}
	
	public boolean validateEmail() {
		boolean validEmail=false;
		if(this.email.contains("@")) {
			if(this.email.endsWith(".com")) {
				validEmail=true;
			}
		}
		else {
			validEmail=false;
		}
		return validEmail;
	}
	public boolean validatePassword() {
		boolean hasLetter=false;
		boolean hasDigit=false;
		boolean hasSpecial=false;
		for(char ch : this.password.toCharArray()) {
			if(Character.isLetter(ch)) {
				hasLetter=true;
			}
			else if(Character.isDigit(ch)) {
				hasDigit=true;
			}
			else {
				hasSpecial=true;
			}
		}
		return hasLetter&&hasDigit&&hasSpecial;
	}
	
	public static void main(String[] args) {
		UserRegistration usr=new UserRegistration("Bharath Reddy","123@gmail.com","Bha@12");
		boolean a,b,c;
		a=usr.validateEmail();
		b=usr.validateName();
		c=usr.validatePassword();
		
		if (a&&b&&c) {
			System.out.println("User created Successfully");
		}
		else {
			System.out.println("Check the credentials again!!");
		}
		
		UserRegistration usr1=new UserRegistration("Bharath Reddy","123gmail.com","Bha@");
		boolean a1,b1,c1;
		a1=usr1.validateEmail();
		b1=usr1.validateName();
		c1=usr1.validatePassword();
		
		if (a1&&b1&&c1) {
			System.out.println("User created Successfully");
		}
		else {
			System.out.println("Check the credentials again!!");
		}
		
	}

}
