import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] a = new int[10];
        int count = 0;
        System.out.println("Write 10 numbers");
        for(int i = 0; i < a.length; i++){
            a[i] = scanner.nextInt();
        }
        for(int i = 0; i < a.length; i++){
            if(a[i] % 3 ==0 || a[i] == 0){
                count++;
            }
        }
        System.out.println("Count: " + count);
    }
}