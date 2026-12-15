import java.util.*;

class Program407
{
    public static void main(String A[] )
    {
        ArrayList <Integer> aobj = new ArrayList<Integer>();    

        aobj.add(11);
        aobj.add(21);
        aobj.add(51);
        aobj.add(101);
        aobj.add(111);
        
        System.out.println(aobj);
        System.out.println(aobj.size());    // 5 size
        System.out.println(aobj.get(2));     // index 51 size

        aobj.remove(2);  // tow hi index aahe

        System.out.println(aobj);
    }
}