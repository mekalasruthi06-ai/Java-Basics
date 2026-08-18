import java.util.*;
class Main
{
	public static void main(String[] args) {
	    Scanner s=new Scanner(System.in);
		System.out.println("enter a number 1:");
		int a=s.nextInt();
		int b=s.nextInt();
		int c=s.nextInt();
		if(a>b & b>c)
		{
		    System.out.println(" a is great");
		}
		else if(b>c)
		{
		    System.out.println("b is great");
		}
		else{
		    System.out.println("c is great");
		}
		s.close();
	}
}
