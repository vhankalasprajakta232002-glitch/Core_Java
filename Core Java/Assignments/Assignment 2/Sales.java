class SalesManager
{
  int id;
  String name;
  double salary;
  double incentive;
  int target;
 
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

void setIncentive(double i)
{
  this.incentive=i;
}
void setTarget(int t)
{
  this.target=t;
}

}

class SalesManagerTest
{

  public static void main(String[] args)

  {

     SalesManager sm1=new SalesManager();


    sm1.setId(1);
    sm1.setName("Tejas");
    sm1.setSalary(30000);
    sm1.setIncentive(1000);
    sm1.setTarget(50);

    System.out.println("salesManager details:" + "SalesManager_id=" +sm1.id+ ",SalesManager_name=" +sm1.name+ ",SalesManager_salary=" +sm1.salary+ ",SalesManager_incentive=" +sm1.incentive+ ",SalesManager_Target" +sm1.target);



}

}
