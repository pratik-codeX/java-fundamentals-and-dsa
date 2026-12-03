#include<iostream>
using namespace std;

int Strlen(char *str)
{
    volatile int n = 0;

    // Logic
    if(*str == '\0')
    {
        return 0;
    }
   
    str++;
    n++;
    
    return Strlen(str)+ n;
}

int main()
{
    int iRet = 0;
    char arr[20];

    printf("Enter string :");
    scanf("%s",arr);

    iRet = Strlen(arr);

    printf("%d",iRet);

    return 0;
}