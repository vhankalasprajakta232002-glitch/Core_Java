class PlacedStudent
{
 
 int  frn;
 String studentName;
 double distanceCovered;
 String companyName;
 String designation;
}

class PlacedStudentTest
{

  public static void main(String[] args)

  {

    PlacedStudent ps1=new PlacedStudent();

    System.out.println(ps1);
    
   System.out.println("student details:" +"frn=" + ps1.frn + ",Name=" +ps1.studentName+ ",distance_coverd=" +ps1.distanceCovered + ",companyName=" +ps1.companyName+ ",designation=" +ps1.designation);

   ps1.frn=101;
   ps1.studentName="Shivani";
   ps1.distanceCovered=10.6;
   ps1.companyName="Wipro";
   ps1.designation="Java Developer";
    
 
   System.out.println("student details:" +"frn=" + ps1.frn + ",Name=" +ps1.studentName+ ",distance_coverd=" +ps1.distanceCovered + ",companyName=" +ps1.companyName+ ",designation=" +ps1.designation);


}


}
