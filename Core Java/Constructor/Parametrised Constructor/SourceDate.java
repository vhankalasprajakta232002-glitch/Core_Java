class Date
{

 int day,month,year;
 String dow;

//Parametrized constructor

Date(int d,int m,int y,String dw)
{
this.day=d;
  this.month=m;
  this.year=y;
  this.dow=dw;
}

//Setter Method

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
  this.dow=str;
}

//Metter Method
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
  return this.dow;
}

void display()
{

System.out.println("Date Details=" +getDay()+ "/" +getMonth()+ "/" +getYear()+ " ,Today's Day=" +getDow());

System.out.println("Day is:" +this.day);

System.out.println("month is:" +this.month);

System.out.println("year is:" +this.year);

System.out.println("Day of Week is:" +this.dow);


}

}

 
class Test
{

  public static void main(String[] args)

  {
    Date d1=new Date(14,2,2026,"Saturday"); //object creation using parametrised call
   d1.display();                            //print default value
    

System.out.println("------Ater Setting New values--------");
    d1.setDay(9);

    d1.setMonth(2);
    d1.setYear(2026);

    d1.setDow("Monday");

d1.display();


  }

}
    