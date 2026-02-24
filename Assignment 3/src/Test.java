import java.util.Scanner;

public class Test {

	public static void main(String[] args) {
		
		int[] array; // reference of array 
		array =new int[5];
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter elements in array:");
		
		for(int i=0; i<array.length; i++)
		{
			array[i]=sc.nextInt();
			
		}

		System.out.println("Enter elements in array:");
		
		for(int i=0; i<array.length; i++)
		{
			System.out.println(array [i]);
		} 
		 
		
		for(int ele:array)
		{
			System.out.println(ele);
		}
	
	}
}

