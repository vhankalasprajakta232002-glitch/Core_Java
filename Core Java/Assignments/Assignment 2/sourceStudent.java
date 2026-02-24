class Student
{
  int frn;
  String studentName;
  double distanceCovered ;
 

void setFrn(int f)
{
  this.frn=f;
}

void setStudentName(String name)
{
  this.studentName=name;
}

void setDistanceCovered(double Dc)
{
  this.distanceCovered=Dc;
}

}


class StudentTest
{

  public static void main(String[] args)

  {

    Student s1=new Student();
    
   s1.setFrn(1);
   s1.setStudentName("Prajakta");
   s1.setDistanceCovered(4.5);
    

System.out.println("student details:" +"frn=" + s1.frn + " ,Name=" + s1.studentName + " ,distance_covered=" +s1.distanceCovered);

}


}
