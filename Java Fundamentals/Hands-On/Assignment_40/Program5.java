class Logic
{
    void Display(char c)
    {
        if(c == 'g')
        {
            System.out.println();
            return;
        }

        System.out.print(c+" ");
        c = (char)(c+1);
        Display(c);
    }  
}

public class Program5
{
    public static void main(String[] args) 
    {
        Logic obj = new Logic();

        obj.Display('a');
    }
}