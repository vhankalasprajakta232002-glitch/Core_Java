class Employee
{
	 String empName;
	 double salary;
	 static double bonusRate=500;


 Employee(String name, double salary)
 {
	 this.empName=name;
	 this.salary=salary;
 }

 static void updateBonusRate(double newBonusRate)
 {
	 bonusRate=newBonusRate;
 }

 double calculateSalary()
 {
	 return salary + (salary * bonusRate /100);
	 
 }
void display()
{
	System.out.println("emp Name:"+empName);
	System.out.println("Basic Salary:"+salary);
	System.out.println("emp Toatal Salary:"+calculateSalary());
}

}
public class EmployeeTest {

	public static void main(String[] args) {
		
		Employee e1=new Employee("uddhav",200);
		Employee e2=new Employee("Shivani",100);
		
		e1.display();
		System.out.println("------------------------------------");
		e2.display();
		System.out.println("----------------------------------------");
		Employee.updateBonusRate(600);
		e1.display();
		

	}

}
