class Emp
{
  int id;
  String name;
  double salary;
 
}

class EmpTest
{

  public static void main(String[] args)

  {

     Emp e1=new Emp();

    System.out.println(e1);
    
   System.out.println("Emp details:" + ",Emp_id=" +e1.id+ ",Emp_name=" +e1.name+ ",Emp_salary=" +e1.salary);

   e1.id=101;
   e1.name="Prajakta";
   e1.salary=50400;


 System.out.println("Emp details:" + ",Emp_id=" +e1.id+ ",Emp_name=" +e1.name+ ",Emp_salary=" +e1.salary);

}


}
