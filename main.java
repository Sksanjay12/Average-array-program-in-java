import java.util.Scanner;
public class main {
    public static void main(String[]args) {
        
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int[] a = new int[x];
        int sum = 0;
        
        for (int i=0;i<x;i++){
            a[i] = sc.nextInt();
            sum+=a[i];
            
        }
        for (int i=0;i<x;i++){
            System.out.println(a[i]);
        }
        double avg = sum/5.0;
        
        int count=0;
        for (int i=0;i<x;i++){
            if (a[i]<avg){
                count++;
            }
        }
        System.out.printf("%.2f%n",avg);
        System.out.println(count);
    }
}
