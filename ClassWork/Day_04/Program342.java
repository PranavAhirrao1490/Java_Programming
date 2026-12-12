import java.util.Scanner;
class Program342
{
    public static void main(String A[])
    {
        // int Arr [5] = {10}; // not Allowed   
        
        int Arr = new int [5];
        int icnt = 0;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the Elements : ");

        for(icnt = 0; icnt < Arr.length ; icnt++)
        {
            Arr[icnt] = scanner.nextInt();
        }
        
        System.out.println("Elements of the Array are : ");
        for(icnt = 0; icnt <Arr.length ; icnt++)
        {
            System.out.println(Arr[icnt]);
        }
        
    }
}
