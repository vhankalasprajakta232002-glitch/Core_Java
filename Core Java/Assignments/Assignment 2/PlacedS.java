class PlacedStudent
{
 
 int  frn;
 String studentName;
 double distanceCovered;
 String companyName;
 String designation;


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

void setCompanyName(String CN)
{
  this.companyName=CN;
}
void setDesignation(String d)
{
 this.designation=d;
}

}
class PlacedStudentTest
{

  public static void main(String[] args)

  {

    PlacedStudent ps1=new PlacedStudent();

   ps1.setFrn(232002);
   ps1.setStudentName("Raja");
   ps1.setDistanceCovered(5.5);
   ps1.setCompanyName("capgemini");
   ps1.setDesignation("Java Developer");
 
   System.out.println("student details:" +"frn=" + ps1.frn + ",Name=" +ps1.studentName+ ",distance_coverd=" +ps1.distanceCovered + ",companyName=" +ps1.companyName+ ",designation=" +ps1.designation);


}


}
