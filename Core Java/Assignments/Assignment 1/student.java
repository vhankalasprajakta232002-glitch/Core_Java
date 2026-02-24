class Student
{
  int frn;
  String name;
  double distance_covered ;
 
}

class StudentTest
{

  public static void main(String[] args)

  {

    Student s1=new Student();

    System.out.println(s1);
    
   System.out.println("student details:" +"frn=" + s1.frn + ",Name=" +s1.name+ ",distance_coverd=" +s1.distance_covered);

   s1.frn=8855;
   s1.name="Prajakta";
   s1.distance_covered=5.5;
    

System.out.println("student details:" +"frn=" + s1.frn + " ,Name=" + s1.name + " ,distance_covered=" +s1.distance_covered);

}


}
