import java.util.Scanner;
class Program344
{
    public static void main(String A[])
    {
        
        
        
        int icnt = 0,iSize = 0;
        int ptr[] = null;     // int *ptr = NULL; c and c++

        Scanner scanner = null;

        scanner = new Scanner(System.in);

        System.out.println("Enter the number of elements : ");
        iSize = scanner.nextInt();

        

       // step 1 : Allocate the memory 
        ptr = new int[iSize];

        // Step 2 : use the memory
        System.out.println("Enter the Elements : ");

        for(icnt = 0; icnt < ptr.length ; icnt++)
        {
            ptr[icnt] = scanner.nextInt();
        }
        
        System.out.println("Elements of the Array are : ");
        for(icnt = 0; icnt <ptr.length ; icnt++)
        {
            System.out.println(ptr[icnt]);
        }
        // deallcate the memory

        scanner = null;
        ptr = null;

        System.gc();
        
    }
}
