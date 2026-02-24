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

  System.out.println("Bank Account Details" +"acc_no=" +ba1.getAccountNumber()+ ",holder_name=" +ba1.getHolderName()+ ",current_balance=" +ba1.getCurrentBalance()+ ",interestRate=" +ba1.getInterestRate());

}



}