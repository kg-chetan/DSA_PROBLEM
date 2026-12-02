class HollowSquare{

  public static void main(String [] args){
	 int n=5;
	 int i=1;
	 int j=1;
    /*
	for(i=1;i<=n;i++)
	 {
		for(j=1;j<=n;j++){ 
		 if(i==1 || i==n || j==1 ||j==n)
		 {
			 System.out.print("*");
		 }else{
			 System.out.print(" ");
		 }
		}
		 System.out.println();
	 }
	 */
   // using single loop
    while(i<=n){
		if(i==1 || i==n || j==1 ||j==n)
		{
			System.out.print("*");
		}else{
			System.out.print(" ");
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