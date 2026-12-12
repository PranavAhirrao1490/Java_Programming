import java.util.Scanner;
class Program345
{
    public static int Summation(int Arr[])
    {
        int iCnt = 0;
        int iSum = 0;

        for(iCnt = 0; iCnt < Arr.length; iCnt++)
        {
            iSum = iSum + Arr[iCnt];
        }
        return iSum;
    }

    public static void main(String A[])
    {
        
        int icnt = 0,iSize = 0,iRet = 0;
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
        iRet = Summation(ptr);

        System.out.println("Addition is : "+iRet);
        // deallcate the memory

        scanner = null;
        ptr = null;

        System.gc();
        
    }
}
