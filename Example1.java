class Example1{
	public static void main(String [] args){
	//  merge string alternate
		String word1 = "abc";
		String word2 =  "pqr";  
	  String  result=mergeStringAlternate(word1,word2);
	  System.out.println("merge string alternate : "+result);
      }
	  public static String mergeStringAlternate(String word1,String word2)
	  {
		 StringBuilder res=new StringBuilder(word1.length()+word2.length()); 
		 int i=0;
		 while(i<word1.length() || i< word2.length())
		 {
			 if(i<word1.length())
			 {
			  res.append(word1.charAt(i));
			 }
			 if(i<word2.length())
			 {
			  res.append(word2.charAt(i));
			 }
		i++;
		 }
		 return res.toString();
	  }
}
		