class CanPlaceFlowers{
	public static void main(String [] args){
	  int []flowerbed = {1,0,0,0,1};
	  int noOfPlants = 1; 
	  boolean res=caFloerplaceOrNot(flowerbed,noOfPlants);
	   System.out.println(res);

      }
	  public static boolean caFloerplaceOrNot(int [] flowerbed,int  noOfPlants)
	  {
		 int count=0;
		 for(int i=0;i<flowerbed.length;i++)
		 {
           if (flowerbed[i] == 0
                && (i == 0 || flowerbed[i-1] == 0)
                && (i == flowerbed.length-1 || flowerbed[i+1] == 0))			 {
				 flowerbed[i]=1;
				 count++;
			 }
		 }
		 if(count>=noOfPlants){
			 return true;
		 }
		 else{
			  return false;
		 }
	  }
}
		