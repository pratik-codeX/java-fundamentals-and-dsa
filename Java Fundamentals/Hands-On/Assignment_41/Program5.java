/*
Write a recursive program which accept number from user and return its
product of digits.

Input :523
Output :30
*/

class Logic
{
    static int mult = 1;

    int Mult(int iNo)
    {
        if(iNo != 0)
        {
            mult = mult * (iNo % 10);

            iNo = iNo / 10;

            return Mult(iNo/10);
        }

        return mult;
    }  
}

public class Program5
{
    public static void main(String[] args) 
    {
        Logic obj = new Logic();

        System.out.println(obj.Mult(523));
    }
}