class BankAccount
{

 int accountNumber;
 String holderName;
 double currentBalance;
 double interestRate;


void setAccountNumber(int ac)
{
  this.accountNumber=ac;
}

void setHolderName(String name)
{
  this.holderName=name;
}

void setCurrentBalance(double balance)
{
  this.currentBalance=balance;
}

void setInterestRate(double IR)
{
  this.interestRate=IR;
}

int getAccountNumber()
{
   return this.accountNumber;
}

String getHolderName()
{
  return this.holderName;
}

double getCurrentBalance()
{
  return this.currentBalance;
}

double getInterestRate()
{
  return this.interestRate;
}

void display()
{
 System.out.println("Account Number is      :"  + this.accountNumber);

 System.out.println("Account Holder Name is :"  + this.holderName);

 System.out.println("current Balance is     :"  + this.currentBalance);

 System.out.println("Interest Rate  is      :"  + this.interestRate);

}

}

class BankAccountTest
{
 public static void main (String[] args)
 {

  BankAccount ba1=new BankAccount();
   
 ba1.setAccountNumber(12345);
 ba1.setHolderName("Rani");
 ba1.setCurrentBalance(1000);
 ba1.setInterestRate(7.5);


ba1.display();
 }


}