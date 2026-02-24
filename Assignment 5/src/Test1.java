class Student {
	 int frn;
		String name;
		double distancecovered;
		 static int count;
		 
		 static
		 {
			 count=0;
		 }

		Student() {
			this.frn = 0;
			this.name = "not given";
			this.distancecovered = 0.0;
			count++;
		}

		Student(int frn, String name, double distancecovered) {
			this.frn = frn;
			this.name = name;
			this.distancecovered = distancecovered;
			count++;
		}

		

		int getFrn() {
			return frn;
		}

		void setFrn(int frn) {
			this.frn = frn;
		}

		String getName() {
			return name;
		}

		void setName(String name) {
			this.name = name;
		}

		double getDistancecovered() {
			return distancecovered;
		}

		void setDistancecovered(double distancecovered) {
			this.distancecovered = distancecovered;
		}

		static int getCount() {
			return count;
		}

		static void setCount(int count) {
			Student.count = count;
		}

		void display() {
			System.out.println("FRN: " + frn);
			System.out.println("Name: " + name);
			System.out.println("Distance Covered: " + distancecovered);
			
		}
 }
class PlacedStudent extends Student
{
	
    String companyName;
    String designation;
    
    PlacedStudent() {

		super();
		this.companyName = "Wipro";
		this.designation = "Pune";
	}
    
	PlacedStudent(int frn, String studentName, double distanceCovered, String companyName, String designation) {
		super();
		this.companyName = companyName;
		this.designation = designation;
	}

	
	String getCompanyName() {
		return companyName;
	}

	void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	String getDesignation() {
		return designation;
	}

	void setDesignation(String designation) {
		this.designation = designation;
	}

	void display() {
		super.display();
		System.out.println("Company NAme:"+ companyName);
		System.out.println("Designation:" + designation);
	}
}
	
    class Test1
    {
    	public static void main(String[] args)
    	{
    	
    	
    	PlacedStudent ps1=new PlacedStudent(4,"Ajay",600,"TCS","Pune");
    	ps1.display();
    	
    	System.out.println(Student.getCount());
    	
    	
    }
	}