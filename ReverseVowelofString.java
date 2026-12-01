class ReverseVowelofString{
	public static void main(String [] args){
	   String str="leetcode";  
	  String  result=ReverseVowelofString(str);
	  System.out.println("Reverse vowel position : "+result);
      }
	  public static String ReverseVowelofString(String word)
	  {
		 int left=0;
		int right=word.length()-1;
		char ch[]=word.toCharArray();
		while(left<right){
			
			if(!isVowel(ch[left]))
			{
				left++;
			}
			else if(!isVowel(ch[right])){
				right--;
			  	
			}else{
				char temp=ch[left];
				ch[left]=ch[right];
				ch[right]=temp;
				left++;
				right--;
				
			}
			
		}
		return new String(ch);
	  }
	  public static boolean isVowel(char che)
	  {
		   che=Character.toLowerCase(che);
	      return che=='i' || che=='o' || che=='u' || che=='a' || che=='e';
	  }
	  
}
		