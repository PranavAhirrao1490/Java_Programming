import java.util.Scanner;
class program58
{
     public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);

        int ivalue = 0;

        Iteration iteration = new Iteration();
        System.out.println("Enter the frequency");
        ivalue = scanner.nextInt();

        iteration.Display(ivalue);

    }
}
class Iteration
{
    public  void Display(int ino)
    {
        int icnt = 0;

        // input filter
        if(ino <= 0)
        {
            System.out.println("Invalid input");
            return;
        }

        for(icnt = 1; icnt <= ino; icnt++)
        {
            System.out.println("Jay Ganesh..");
        }
        
            
    }
}