import java.util.Scanner;
public class Main {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = sc.nextInt();
        int haha = num-1;
        for(int row = 1; row<=num;row++){
            for(int col = 1;col<=row;col++){
                System.out.print(num+" ");
            }
            haha = haha - 1;
            System.out.println();
        }
            
    }
}