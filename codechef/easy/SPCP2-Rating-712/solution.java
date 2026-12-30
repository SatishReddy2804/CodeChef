import java.util.*;
import java.lang.*;
import java.io.*;

class CodeChef{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int x=sc.nextInt();
            int n=sc.nextInt();
            int planes=(n+99)/100;
            System.out.println(Math.max(0,planes-x));
        }
    }
}
