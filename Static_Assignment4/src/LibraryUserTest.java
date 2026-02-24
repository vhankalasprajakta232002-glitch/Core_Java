class LibraryUser
{
	String userName;
	int lateDays;
	static double charge=50;



LibraryUser(String userName, int lateDays) {
		
		this.userName = userName;
		this.lateDays = lateDays;
	}
double totalFine()
{
	return lateDays * charge;
}
void display()
{
	System.out.println("username is:"+userName);
	System.out.println("late days :"+ lateDays);
	System.out.println("total fine "+ totalFine());
}
}
public class LibraryUserTest {

	public static void main(String[] args) {
		
		LibraryUser l1=new LibraryUser("Raj",2);
		
		LibraryUser l2=new LibraryUser("jija",4);
		
       l1.display();
       System.out.println("---------------------------------");
       l2.display();
       
       
	}

}
