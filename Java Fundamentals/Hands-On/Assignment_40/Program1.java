/*
1. Write a recursive program which display below pattern.

Input :5

Output :    *   *   *   *   *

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
        
            System.out.print(" * ");
            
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