/*
Write a recursive program which accept string from user and count number
of characters.

Input : Hello
Output : 5

 */

import java.util.Scanner;

class Logic
{
    public int strLen(String str)
    {
        if(str == null)
        {
            return -1;
        }
        return strLen(str,0);
    }
   
    private int strLen(String str,int n)
    {
        if(n < str.length())
        {
            return (strLen(str,n+1));
        }
        else
        {
            return n;
        }
    }
}

public class Program3
{
    public static void main(String[] args) 
    {
        Logic obj = new Logic();

        System.out.println("Enter String : ");
        Scanner sobj = new Scanner(System.in);
        String st = sobj.nextLine();

        System.out.println(obj.strLen(st));
    }
}
