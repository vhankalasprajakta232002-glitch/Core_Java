import java.util.Scanner;

public class AlternateNumber {

	public static void main(String[] args) {
		
		int[] arr;
		
		arr=new int[6];
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the elements in array:");
	    
		for(int i=0; i<arr.length; i++) 
		{
			arr[i]=sc.nextInt();
			
		}

	  for(int i=0; i<arr.length; i=i+2)
	  {
		  System.out.println("Alternate number is:"+arr[i]);
	  }
			

}
}