// Static and non-static methods
// Static methods can be accessed directly and non static methods need object to call them and execute

public class TypesOfMethods {
	// Static Methods
	
	
	//A method with arguments and return type
		public static int method1(int x, int y) {
			return x+y;
		}
		
		//A method without args and no return type(bo return type -- void is used)
		public static void method2() {
			int x=10;
			int y=20;
			System.out.println(x+y);
		}
		
		//Method with args and no return type
		public static void method3(int x, int y) {
			System.out.println(x+y);
		}
		
		//Method without args and return type
		public static String method4() {
			return "Bharath";
		}
		
		/*public static void main(String[] args) {
			method1(10,20);
			method2();
			method3(10,20);
			method4();
		}*/

		
//A method with arguments and return type
	public int method11(int x, int y) {
		int a=x+y;
		System.out.println("Output of method11 : " + a);
		return a;
	}
	
	//A method without args and no return type(bo return type -- void is used)
	public void method21() {
		int x=10;
		int y=20;
		System.out.println(x+y);
	}
	
	//Method with args and no return type
	public void method31(int x, int y) {
		System.out.println(x+y);
	}
	
	//Method without args and return type
	public String method41() {
		System.out.println("Output of method41");
		return "Bharath";
	}
	
	public static void main(String[] args) {
		TypesOfMethods t = new TypesOfMethods();
		t.method11(10, 20);
		t.method21();
		t.method31(10, 20);
		t.method41();
	}
	
}