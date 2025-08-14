package com.dev.stringreferencedatatype;

public class UniversityEnrollment {
	
	private int studentId;
	private String studentName;
	private String branch;
	
	public UniversityEnrollment(int studentId,String studentName,String branch) {
		this.studentId=studentId;
		this.studentName=studentName;
		this.branch=branch;
	}
	
	@Override
	public String toString() {
		return "Student Id : "+studentId+
				" Name : "+studentName+
				" Branch : "+branch;
	}
	
	@Override
	public int hashCode() {
		return Integer.hashCode(studentId);
	}
	
	@Override
	public boolean equals(Object obj) {
		if(this ==obj) {
			return true;
		}
		else if(obj == null || getClass() !=obj.getClass()) {
			return false;
		}
		else {
			UniversityEnrollment uenr=(UniversityEnrollment) obj;
			return this.studentId==uenr.studentId;
		}
	}

	public static void main(String[] args) {
		UniversityEnrollment u1=new UniversityEnrollment(101,"Bharath","CSE");
		UniversityEnrollment u2=new UniversityEnrollment(101,"Bharath1","CSE");
		UniversityEnrollment u3=new UniversityEnrollment(102,"Smith","ECE");
		
		System.out.println(u1);
		System.out.println(u2);
		System.out.println(u3);
		
		System.out.println("u1 equals u2 ? :" +u1.equals(u2));
		System.out.println("u1 equals u3 ? :" +u1.equals(u3));
		
		System.out.println("Hashcode of u1 : " +u1.hashCode());
		System.out.println("Hashcode of u2 : " +u2.hashCode());
		System.out.println("Hashcode of u3 : " +u3.hashCode());

	}

}
