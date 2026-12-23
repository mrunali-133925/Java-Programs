class Employee{
	void abc() {
		System.out.println("hello");
	}
}

class Manager extends Employee{
	void show() {
		System.out.println("i am manager");	
		}
	}

public class Assignment4 {

	public static void main(String[] args) {
		Manager m= new Manager();
		m.show();
		Employee e=new Employee();
		e.abc();

	}

}