import java.util.*;

class Program410
{
    public static void main(String A[] )
    {
        ArrayList <String> aobj = new ArrayList<String>();    

        aobj.add("PPA");
        aobj.add("LB");
        aobj.add("PYTHON");
        aobj.add("LSP");
        aobj.add("ANGULAR");
        
        System.out.println(aobj);
        System.out.println(aobj.size());    
        System.out.println(aobj.contains("LSP"));
        System.out.println(aobj.get(2));     

        aobj.remove(2);  

        System.out.println(aobj);
    }
}