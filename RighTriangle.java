class RighTriangle{

       public static void main(String [] args)
       {
	  
    /*	  for(int i=1;i<=4;i++){
			for(int j=1;j<=i;j++){
				 System.out.print("*"); 
				
			}
			System.out.println(); 
		}
	*/
    // using single loop	
	 int i=1,j=1;
	   while(i<=5)
	   {
		   System.out.print("*"); 
		   
		   if(i==j){
			   System.out.println();
			   i++;
			   j=1;
		   }else{
			   j++;
		   }
		   
	   }
	  
		
		}

   }