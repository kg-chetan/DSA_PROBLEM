class RightAalignedTrianglePattern
{
     public static void main(String [] args){
	  int n=5;
	  /*
      for(int i=1;i<=5;i++){
		  for(int spaces=1;spaces<=(n-i);spaces++)
		  {
	        System.out.print(" "); 

		  }
		  for(int k=1;k<=i;k++)
		  {
	        System.out.print("*"); 

		  }
		   System.out.println(); 
	  }
    */
	
	// but usig single loop
    int i=1,j=1;
	 while(i<=n){
		 if(j<=(n-i)){
			 System.out.print(" ");	 
		 }else{
			 System.out.print("*");
		 }
		 if(j==n){
			 System.out.println(); 
             i++;
			 j=1;
			 
		 }else{ 
			 j++;
		 }
	 }

    }



}