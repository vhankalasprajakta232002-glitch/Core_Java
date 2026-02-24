class Date
{

 int Day,Month,Year;
 String Dow;


void setDay(int d)
{
  this.Day=d;
}

void setMonth(int m)
{
  this.Month=m;
}

void setYear(int Y)
{
  this.Year=Y;
}

  void setDow(String str)
  {
  this.Dow=str;
  }

}

 
class Test
{

  public static void main(String[] args)

  {
    Date d1=new Date();
    
    d1.setDay(9);

    d1.setMonth(2);
    d1.setYear(2026);

    d1.setDow("Monday");

System.out.println("Date details=" +d1.Day+ "/" +d1.Month+ "/" +d1.Year+ ",Today's day=" +d1.Dow);

  }

}
    