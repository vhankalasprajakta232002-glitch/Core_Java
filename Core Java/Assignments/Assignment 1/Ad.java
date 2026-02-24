class Admin
{
  int id;
  String name;
  double salary;
  double allowance;
 
}

class AdminTest
{

  public static void main(String[] args)

  {

     Admin a1=new Admin();

    System.out.println(a1);
    
   System.out.println("Admin details:" + ",Admin_id=" +a1.id+ ",Admin_name=" +a1.name+ ",Admin_salary=" +a1.salary+ ",Admin_allowance" +a1.allowance);

   a1.id=101;
   a1.name="Prajakta";
   a1.salary=50400;
   a1.allowance=500.00;


 System.out.println("Admin details:" + ",Admin_id=" +a1.id+ ",Admin_name=" +a1.name+ ",Admin_salary=" +a1.salary+ ",Admin_allowance" +a1.allowance);



}


}
