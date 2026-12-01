class ReverseTheWord{

   // java is programming
   // programming is java

 public static void main(String [] args){
  
   String str="java is programming";
   StringBuilder res=new StringBuilder();

   String [] words=str.split("\\s+");
   for(int i=words.length-1;i>=0;i--)
   {
     res.append(words[i]);
      if(i>0){
      res.append(' ');
    }
  }
 System.out.println("reverse word will be ->"+res);
 }

}