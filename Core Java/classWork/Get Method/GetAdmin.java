class Admin
{
  int id;
  String name;
  double salary;
  double allowance;

void setId(int i)
{
  this.id=i;
}

void setName(String n)
{
  this.name=n;
}

void setSalary(double sal)
{
  this.salary=sal;
}

void setAllowance(double allow)
{
  this.allowance=allow;
}

int getId()
{
 return this.id;
}

String getName()
{
 return this.name;
}

double getSalary()
{
  return this.salary;
}

double getAllowance()
{
 return this.allowance;
}

}
class AdminTest
{

  public static void main(String[] args)

  {

     Admin a1=new Admin();

     Admin a2=new Admin();


     a1.setId(101);
     a1.setName("Prajakta");
     a1.setSalary(25000);
     a1.setAllowance(5000);


     a2.setId(102);
     a2.setName("Shivani");
     a2.setSalary(30000);
     a2.setAllowance(4000);



   System.out.println("Admin details:" + ",Admin_id=" +a1.getId()+ ",Admin_name=" +a1.getName()+ ",Admin_salary=" +a1.getSalary()+ ",Admin_allowance="   +a1.getAllowance());


 System.out.println("Admin details:" + ",Admin_id=" +a2.getId()+ ",Admin_name=" +a2.getName()+ ",Admin_salary=" +a2.getSalary()+ ",Admin_allowance=" +a2.getAllowance());



  }


}
