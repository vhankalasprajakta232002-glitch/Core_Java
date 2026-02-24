class Date
{

 int day,month,year;
 String Dow;


void setDay(int d)
{
  this.day=d;
}

void setMonth(int m)
{
  this.month=m;
}

void setYear(int Y)
{
  this.year=Y;
}

  void setDow(String str)
  {
  this.Dow=str;
  }

int getDay()
{
  return this.day;
}

int getMonth()
{
  return this.month;
}

int getYear()
{
  return this.year;
}

String getDow()
{
  return this.Dow;
}

void display()
{

System.out.println("Date Details=" +getDay()+ "/" +getMonth()+ "/" +getYear()+ " ,Today's Day=" +getDow());

System.out.println("Day is:" +this.day);

System.out.println("Day is:" +this.month);

System.out.println("Day is:" +this.year);

System.out.println("Day is:" +this.Dow);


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

d1.display();


  }

}
    