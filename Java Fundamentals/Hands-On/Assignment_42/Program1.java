/*
1. Write a recursive program which accept number from user and display below
pattern.

Input :5
Output :5   *   4   *   3   *   2   *   1   *

*/

class Logic
{  
    void Display(int i)
    {
        if(i == 0)
        {
            System.out.println();
            return;
        }

            System.out.print(i+" * ");
            
            Display(i-1);
        
    }
}

public class Program1
{
    public static void main(String[] args) 
    {
        Logic obj = new Logic();
       

       obj.Display(5);
    }
}