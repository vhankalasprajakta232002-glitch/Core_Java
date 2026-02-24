class ElectricityBill
{
	String customerName;
	int unitCount;
	static double ratePerUnit=7;
	

	ElectricityBill(String name, int unit)
	{
		this.customerName=name;
		this.unitCount=unit;
	}
	
	static void updateRate(double newRate)
	{
		ratePerUnit=newRate;
		
	}
	
	double calculateBill()
	{
		return unitCount * ratePerUnit;
	}
	
	void display()
	{
		System.out.println("customer Name:"+customerName);
		System.out.println("unit count :"+unitCount);
		System.out.println("total bill:"+calculateBill());
	}
}

public class ElectricityBillTest {

	public static void main(String[] args) {
		
		ElectricityBill e1=new ElectricityBill("ravi",20);
		ElectricityBill e2=new ElectricityBill("Prajakta",30);
		
		 e1.display();
		 System.out.println("---------------------------------");
		 e2.display();
		 System.out.println("---------------------------------");
		 ElectricityBill.updateRate(10);
		 e2.display();
		

	}

}
