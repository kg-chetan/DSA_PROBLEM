class DiamondPattern{
     public static void main(String [] args)
    {
     // print diamond
	 
	 int n=5;
	 int i=1,j=1;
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
		i=n-1;
		 while(i>=1){
		
		 if(j<=(n-i)){
			 System.out.print(" ");	 
		 }else{
			 System.out.print("*");
		 }
		 if(j==n+i-1){
			System.out.println(); 
             i--;
			 j=1;
			 
		 }else{ 
			 j++;
		 }
		}
    }



}