/*
Write a recursive program which accept number from user and return
summation of its digits.
*/

class Logic
{
    static int Digit = 0;
    static int Sum = 0;
    //static int i = 1;
    int Sum(int iNo)
    {    
        /*if(iNo != 0)
           {
            Digit = iNo % 10;

            Sum = Digit + Sum;
            iNo = iNo / 10;
        }
        else
        {
            return Sum;
        }*/

        if(iNo == 0)
        {
            return 0;
        }

        return (iNo % 10)+Sum(iNo/10);
        
    }
}
public class Program2
{
    public static void main(String[] args) 
    {
        Logic obj = new Logic();
        
        System.out.println("Summation of Digit is : "+obj.Sum(55));
    }
}