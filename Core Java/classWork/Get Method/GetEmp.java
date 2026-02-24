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


}


class EmpTest
{

  public static void main(String[] args)

  {

     Emp e1=new Emp();

    
     e1.setId(1);
     e1.setName("Uddhav");
     e1.setSalary(25000);

 System.out.println("Emp details:" + ",Emp_id=" +e1.getId()+ ",Emp_name=" +e1.getName()+ ",Emp_salary=" +e1.getSalary());

}


}
