class HR
{
  int id;
  String name;
  double salary;
  double commission;
 
}

class HRTest
{

  public static void main(String[] args)

  {

     HR h1=new HR();

    System.out.println(h1);
    
   System.out.println("HR details:" + "HR_id=" +h1.id+ ",HR_name=" +h1.name+ ",HR_salary=" +h1.salary+ ",HR_commission=" +h1.commission);

   h1.id=101;
   h1.name="Prajakta";
   h1.salary=50400;
   h1.commission=10300;


 System.out.println("HR details:" + "HR_id=" +h1.id+ ",HR_name=" +h1.name+ ",HR_salary=" +h1.salary+ ",HR_commission=" +h1.commission);

}

}
