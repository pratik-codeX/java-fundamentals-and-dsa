/*
Write a recursive program which accept number from user and return its
factorial.

Input :5
Output :120
 */

class Logic
{
    int Fact(int iNo)
    { 
        if(iNo == 1 || iNo == 0)
        {
            return 1;
        }

        return iNo * Fact(iNo -1);
    }
}

public class Program4
{
    public static void main(String[] args) 
    {
        Logic obj = new Logic();

        System.out.println(obj.Fact(5));
    }
}
