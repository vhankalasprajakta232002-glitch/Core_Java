class BankAccount
{

 int accountNumber;
 String holderName;
 double currentBalance;
 double interestRate;
}

class BankAccountTest
{
 public static void main (String[] args)
 {

  BankAccount ba1=new BankAccount();


  System.out.println(ba1);

  System.out.println("Bank Account Details" +"acc_no=" +ba1.accountNumber+ ",holder_name=" +ba1.holderName+ ",current_balance=" +ba1.currentBalance+ ",interestRate" +ba1.interestRate);

ba1.accountNumber=999888;
 ba1.holderName="Uddhav";
 ba1. currentBalance=50000;
 ba1.interestRate=7.5;

 System.out.println("Bank Account Details" +"acc_no=" +ba1.accountNumber+ ",holder_name=" +ba1.holderName+ ",current_balance=" +ba1.currentBalance+ ",interestRate" +ba1.interestRate);

}



}