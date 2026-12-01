import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            int x=sc.nextInt();
            if(x<=10)
            {
                System.out.println("Lower Double");
            }
            else if(x<=15)
            {
                System.out.println("Lower Single");
            }
            else if(x<=25)
            {
                System.out.println("Upper Double");
            }
            else
            {
                System.out.println("Upper Single");
            }
        }
	}
}
