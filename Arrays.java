package javaPractise;
import java.util.Scanner;
public class Arrays {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		int [] numbers=new int[5];
		
	
		
		for(int i =0;i<=numbers.length;i++) {
	      System.out.println( "pls enter a number");
	      numbers[i] = input.nextInt();
		}
		for(int i = 0; i<numbers.length;i++) {
			System.out.println(numbers[i]);
		}

	}
	}

