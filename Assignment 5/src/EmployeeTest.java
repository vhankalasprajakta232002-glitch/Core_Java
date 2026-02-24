class Employee {
	int id;
	String name;
	double salary;

	Employee() {
		this.id = 0;
		this.name = "not given";
		this.salary = 0.0;
	}

	Employee(int id, String name, double salary) {

		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	int getId() {
		return id;
	}

	void setId(int id) {
		this.id = id;
	}

	String getName() {
		return name;
	}

	void setName(String name) {
		this.name = name;
	}

	double getSalary() {
		return salary;
	}

	void setSalary(double salary) {
		this.salary = salary;
	}

	void display() {
		System.out.println("emp_id:" + id);
		System.out.println("emp_name:" + name);
		System.out.println("emp_salary:" + salary);

	}

}

//===========================Admin==================
class Admin extends Employee {
	double allowance;

	Admin() {
		super();
		this.allowance = 0.0;
	}

	Admin(int id, String name, double salary, double allowance) {
		super(id, name, salary);

		this.allowance = allowance;
	}

	double getAllowance() {
		return allowance;
	}

	void setAllowance(double allowance) {
		this.allowance = allowance;
	}

	void display() {
		super.display();
		System.out.println("emp_allowance:" + allowance);
	}

}
// ----------------------salesmanager------------------------

class SalesManager extends Employee {
	double incentive;
	int target;

	SalesManager() {
		super();
		this.incentive = 0.0;
		this.target = 0;
	}

	SalesManager(int id, String name, double salary, double incentive, int target) {
		super(id, name, salary);
		this.incentive = incentive;
		this.target = target;
	}

	double getIncentive() {
		return incentive;
	}

	void setIncentive(double incentive) {
		this.incentive = incentive;
	}

	int getTarget() {
		return target;
	}

	void setTarget(int target) {
		this.target = target;
	}

	void display() {
		super.display();
		System.out.println("incentive is:" + incentive);
		System.out.println("target is:" + target);
	}
}

//----------------------------HR--------------------
class HR extends Employee {
	double commission;

	HR() {
		super();
		this.commission = 0.0;

	}

	HR(int id, String name, double salary, double commission) {
		super(id, name, salary);
		this.commission = commission;
	}

	double getCommission() {
		return commission;
	}

	void setCommission(double commission) {
		this.commission = commission;
	}

	void display() {
		super.display();
		System.out.println("commission is:" + commission);

	}
}

public class EmployeeTest {

	public static void main(String[] args) {

		Employee e = new Employee(101, "Shivani", 2000);
		e.display();

		System.out.println();

		Employee e1 = new Employee();
		e1.display();

		System.out.println();

		Admin a2 = new Admin();
		a2.display();

		System.out.println();

		Admin a1 = new Admin(201, "Riya", 5000, 800);
		a1.display();

		System.out.println();

		SalesManager s1 = new SalesManager(301, "Amit", 7000, 1000, 50);
		s1.display();

		System.out.println();

		HR h1 = new HR(402, "Neha", 6000, 1200);
		h1.display();

	}
}
