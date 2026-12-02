class FloydTriangle{
    public static void main(String [] args)
   {
	   int n=5;
	   int i=1,j=1;
	int num=1;
	/*
    for(int i=1;i<=5;i++)
	{
	 for(int j=1;j<=i;j++)
		{
		 System.out.print(num+" ");	
		 num++;
		}
		System.out.println();	
	}
	*/
	
	//using 
	while(i<=n){
		System.out.print(num+" ");
		
		if(i==j){
			System.out.println();
			i++;
			j=1;
			
		}else{
			j++;
		}
		num++;
		
	}
  }

}