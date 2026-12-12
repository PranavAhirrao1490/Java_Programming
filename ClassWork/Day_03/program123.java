import java.util.Scanner;

class Digit
{
    public void DisplayDigit(int ino)
    {

        int iNo = 9752;
        int iDigit = 0;
      
        if(iNo <= 0)
        {
            iNo = - iNo;
        }
        while(iNo != 0)
        {
        iDigit = iNo % 10;
        iNo = iNo / 10;                         
        System.out.println(iDigit);   
        }
    }
}
class program123
{
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);
        Digit digit = new Digit();

        System.out.println("Enter number : ");
        int ivalue = scanner.nextInt();

        digit.DisplayDigit(ivalue);
    }      

}