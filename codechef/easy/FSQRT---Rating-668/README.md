# FSQRT - Rating 668

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-15T05:52:12.233Z  

```java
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
            float x=sc.nextInt();
            float y=sc.nextInt();
            if((x/y)%2==0)
            {
                System.out.println("Yes");
            }
            else 
            {
                System.out.println("No");
            }
        }
	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/FSQRT)