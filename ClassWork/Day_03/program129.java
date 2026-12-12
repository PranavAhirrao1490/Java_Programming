
import java.util.Scanner;
class Digit
{ 
    public int sumDigits(int ino)
    {
     
        int isum = 0;

        if(ino < 0)
        {
            ino = -ino;
        }
        while (ino != 0)
        {
            isum = isum + (ino % 10);
            ino = ino / 10;
            
        }
        return isum;
            }
}
class program129
{
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);
        Digit digit = new Digit();
        int iRet = 0;

        System.out.println("Enter number");

        int ivalue = scanner.nextInt();

        iRet = digit.sumDigits(ivalue);

        System.out.println("Summation of gitis : "+iRet);

        
    }
}