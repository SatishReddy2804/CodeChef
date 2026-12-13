import java.util.*;
import java.lang.*;
import java.io.*;
class Codechef{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            int n=sc.nextInt();
            String s=sc.next();
            StringBuilder res=new StringBuilder();
            for(int i=0;i<s.length();i++)
            {
                if(s.charAt(i)=='A')
                {
                    res.append('T');
                }
                else if(s.charAt(i)=='T')
                {
                    res.append('A');
                }
                else if(s.charAt(i)=='C')
                {
                    res.append('G');
                }
                else
                {
                    res.append('C');
                }
            }

            System.out.println(res);
        }

    }
}