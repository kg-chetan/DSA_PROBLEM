import java.util.Arrays;
class Example3{
	public static void main(String [] args){
		
	  // Kids With the Greatest Number of Candies
	  int [] candies = {2,3,5,1,3};
      int extraCandies = 3 ;
	  boolean [] res=CheckExtraCandie(candies,extraCandies);
	  System.out.println(Arrays.toString(res));

      }
	  public static boolean[] CheckExtraCandie(int [] candies,int  extraCandies)
	  {
		  boolean [] temp=new boolean[candies.length];
		  int max=candies[0];
		 for(int i=1;i<candies.length;i++)
		 {
			 if(candies[i]>max)
			 {
				 max=candies[i];
			 }
			 
		 }
		 for(int i=0;i<candies.length;i++)
		 {
		    int sum=candies[i]+extraCandies;
			 if(sum>=max)
			 {
				 temp[i]=true;
			 }else{
				  temp[i]=false;
			 }
			 
		 }
		 
		 return temp;
	  }
}
		