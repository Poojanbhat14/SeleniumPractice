import java.util.ArrayList;

public class CoreJava2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] array = { 1,2,3,4,5,6,7,2,16,8,9,66,87,90};
   for(int i=0; i<array.length; i++)
   {
	   if(array[i] % 2==0)
	   {
		   System.out.println(array[i]);
	   }
	   else
	   {
		   System.out.println(array[i] + "is not a multiple of 2");
	   }
   }
   ArrayList<String> a = new ArrayList<String>();
   a.add("Pooja");
   a.add("Bhat");
   a.get(0);
   System.out.println(a.get(0));
   for ( String val :a)
   {
	   System.out.println(val);
	  
   }
 System.out.println(a.contains("nagapati"));
	}

}
