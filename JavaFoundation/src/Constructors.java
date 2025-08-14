public class Constructors {
	//attributes
	
	int empId;
	String empName;
	
	public Constructors() {
		System.out.println("Im a default constructor");
		System.out.println(empId);
		System.out.println(empName);
		System.out.println("********************");
	}
	
	//parameterized constructors with one argument
	public Constructors(int empId) {
		this.empId = empId;
		System.out.println(empId);
		System.out.println(empName);
		System.out.println("********************");
		
	}
	
	public Constructors(String empName) {
		this.empName = empName;
		System.out.println(empId);
		System.out.println(empName);
		System.out.println("********************");
	}
	
	public Constructors(int empId,String empName) {
		this.empId = empId;
		this.empName=empName;
		System.out.println(empId);
		System.out.println(empName);
		System.out.println("********************");
	}
	

	public static void main(String[] args) {
		
		Constructors emp = new Constructors();
		emp.empId = 111;
		emp.empName = "Bharath";
		
		Constructors emp1 = new Constructors(222);
		Constructors emp2 = new Constructors("Bharath");
		Constructors emp3 = new Constructors(333,"Bharath");
		
	}
}
