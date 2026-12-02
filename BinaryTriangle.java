class BinaryTriangle{
      public static void main(String [] args)
	  {


          int n = 5;
        int i = 1, j = 1;
        int k;

        while (i <= n) {

            k = ((i+j)%2 == 0) ? 1 : 0;

            System.out.print(k+" ");

            if (i == j) {
                System.out.println();
                i++;
                j = 1;
            } else {
                j++;
            }
        }
    }
}
  