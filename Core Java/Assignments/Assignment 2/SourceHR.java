class HR
{
  int id;
  String name;
  double salary;
  double commission;
 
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

void setCommission(double com)
{
  this.commission=com;
}


}


class HRTest
{

  public static void main(String[] args)

  {

     HR h1=new HR();

    
     h1.setId(101);
     h1.setName("Akshay");
     h1.setSalary(50000);
     h1.setCommission(5000);

   
 System.out.println("HR details:" + "HR_id=" +h1.id+ ",HR_name=" +h1.name+ ",HR_salary=" +h1.salary+ ",HR_commission=" +h1.commission);

}

}
