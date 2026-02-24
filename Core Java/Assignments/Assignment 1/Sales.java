class SalesManager
{
  int id;
  String name;
  double salary;
  double incentive;
  int target;
 
}

class SalesManagerTest
{

  public static void main(String[] args)

  {

     SalesManager sm1=new SalesManager();

    System.out.println(sm1);
    
   System.out.println("salesManager details:" + "SalesManager_id=" +sm1.id+ ",SalesManager_name=" +sm1.name+ ",SalesManager_salary=" +sm1.salary+ ",SalesManager_incentive=" +sm1.incentive+ ",SalesManager_Target" +sm1.target);

   sm1.id=101;
   sm1.name="Prajakta";
   sm1.salary=50400;
   sm1.incentive=10300;
   sm1.target=50;


System.out.println("salesManager details:" + "SalesManager_id=" +sm1.id+ ",SalesManager_name=" +sm1.name+ ",SalesManager_salary=" +sm1.salary+ ",SalesManager_incentive=" +sm1.incentive+ ",SalesManager_Target" +sm1.target);



}

}
