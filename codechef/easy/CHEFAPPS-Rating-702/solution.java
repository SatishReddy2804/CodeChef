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
            int s=sc.nextInt();
            int x=sc.nextInt();
            int y=sc.nextInt();
            int z=sc.nextInt();
            int a=s-x-y;
            if(a>=z)
            {
                System.out.println(0);
            }
            else if(a+x>=z || a+y>=z)
            {
                System.out.println(1);
            }
            else
            {
                System.out.println(2);
            }
        }
	}
}
