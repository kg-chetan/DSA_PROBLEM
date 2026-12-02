
class PalindromePyramid{
        public static void main(String [] args){
/*		
			1
		   121
		  12321
		 1234321
		123454321

*/
		
			 int n = 5;
        int i = 1, j = 1;
        int k = 1;

        while (i <= n) {

            if (j <= n-i) {
                System.out.print(" ");
            } else {
                System.out.print(k);

                if (j < n) {
                    k++;
                } else {
                    k--;
                }
            }

            if (j == n+i-1) {
                System.out.println();
                i++;
                j = 1;
                k = 1;
            } else {
                j++;
            }
        }
    }
}