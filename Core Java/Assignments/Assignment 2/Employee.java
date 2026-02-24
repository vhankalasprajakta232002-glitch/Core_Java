class Emp
{
  int id;
  String name;
  double salary;
 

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

}


class EmpTest
{

  public static void main(String[] args)

  {

     Emp e1=new Emp();

    
     e1.setId(1);
     e1.setName("Uddhav");
     e1.setSalary(25000);

 System.out.println("Emp details:" + ",Emp_id=" +e1.id+ ",Emp_name=" +e1.name+ ",Emp_salary=" +e1.salary);

}


}
