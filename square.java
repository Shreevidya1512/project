import java.util.Scanner;
public class square {
    public static void main (String[] args){
        Scanner =new Scanner(System.in);
        int N =sc.nextInt();
        for(int i=2;i*i<N;i+=2){
            System.out.println((i*i) + " ");
        }
    }
    
}
