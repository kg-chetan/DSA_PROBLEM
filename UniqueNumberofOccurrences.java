import java.util.Map;
import java.util.HashMap;
import java.util.Set;
import java.util.HashSet;
class UniqueNumberofOccurrences{
  
  //No two values have the same number of occurrences.
  // like 1-->3,2->2,3->1 (ture)
  
   public static void main(String [] args){
   int arr[]={1,2,2,2,1,1,3};
   boolean result= uniqueNumberofOccurrences(arr);
   System.out.println(result); 
   }
   
   public static boolean uniqueNumberofOccurrences(int [] arr)
   {
	   
	  Map<Integer,Integer> map=new HashMap<>();
	  for(int i=0;i<arr.length;i++)
	  {
		  map.put(arr[i],map.getOrDefault(arr[i],0)+1);
	  }
	   
	   // check frequncy
	   Set<Integer> set=new HashSet<>();
     for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
	   int fre=entry.getValue();
		   
		   while(set.contains(fre)){
			   return false;
			   
		   }
		   set.add(fre);
	   }
	   return true;
   }
  


}