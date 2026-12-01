class Example2{
	public static void main(String [] args){
	//  GCD OF TWO STRING
		String word1 = "AAAAAA";
		String word2 =  "AAAA";  
	  String  result=gcdOfTwoString(word1,word2);
	  System.out.println("GCD OF TWO STR : "+result);
      }
	  public static String gcdOfTwoString(String word1,String word2)
	  {
		  if( !(word1+word2).equals(word2+word1))
			  return "";
		 // get length of first string
		 int a=word1.length();
		 int b=word2.length();
		 // 6 4
		 while(b>0){
			 int remainder=a%b;
			 a=b;
			 b=remainder;
		 }
		 return word1.substring(0,a);
		 
	  }
}
		