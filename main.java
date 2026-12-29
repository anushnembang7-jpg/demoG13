package w6;

public class main {
	public static void main(String[]args) {
		main m = new main();
		m.studentInfo();
		
	}
	public void studentInfo() {
		student s = new student();
		
		System.out.println("The name is:"+ s.name);
		System.out.println("The age is:"+ s.age);
		System.out.println("The module is:"+ s.module);
	}

}
