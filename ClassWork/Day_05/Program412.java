import java.util.*;

class Program412
{
    public static void main(String A[] )
    {
      
        ArrayList <Integer> aobj = new ArrayList<Integer>(10);    

        aobj.add(11);
        aobj.add(21);
        aobj.add(51);
        aobj.add(101);
        aobj.add(111);
        
        for(int icnt = 0; icnt < aobj.size(); icnt++)
        {
           System.out.println(aobj.get(icnt));
        }
    }
}