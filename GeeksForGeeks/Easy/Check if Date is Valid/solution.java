import java.util.Scanner;

class GFG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int d = sc.nextInt();
        int m = sc.nextInt();
        int y = sc.nextInt();

        // code here
        if (y<1800 || y>9999 || m<1 || m>12) {
            System.out.print("false");
            return;
        }
        int days[]= {31,28,31,30,31,30,31,31,30,31,30,31};
        
        if (y%4==0 ||y%400==0 && y%100!=0) {
            days[1]=29;
            
        }
        if (d<1 || d>days[m-1] ) {
            System.out.print("false");
            
        }
        System.out.print("true");
        
    }
}