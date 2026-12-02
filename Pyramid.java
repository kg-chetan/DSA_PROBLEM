class Pyramid{
   public static void main(String [] args){
     int n=5;
	/* 
	for(int i = 1;i <= n;i++){
	 for(int space=1;space<=(n-i);space++){
		 System.out.print(" ");
	 }
      for(int j=1;j<=(2*i)-1;j++){
		 System.out.print("*");
	 }
	 	 System.out.println();

	}
	*/
   // using single loop
    int j=1;
	int i=1;
	while(i<=n){
		
		 if(j<=(n-i)){
			 System.out.print(" ");	 
		 }else{
			 System.out.print("*");
		 }
		 if(j==n+i-1){
			System.out.println(); 
             i++;
			 j=1;
			 
		 }else{ 
			 j++;
		 }
		}
		
		
	}
   
   }

