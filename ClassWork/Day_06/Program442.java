import java.util.*;

class Program442
{
    public static void main(String A[])
    {
        // Non Synchronised 
        HashMap <Integer, String> hobj = new HashMap <Integer, String> ();

        hobj.put(11,"Amit");
        hobj.put(12,"Amit");                // Duplicate value
        hobj.put(13,"Rohit");
        hobj.put(14,"pooja");
        hobj.put(13,"RohitX");         // Duplicate key    

        System.out.println(hobj);
    }
}