import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] a = {100, 24, 41, 10, 2, 9, 10};

        for(int i = 0; i < a.length; i++){
            System.out.print(a[i] + " ");
        }
        System.out.println();
        System.out.println("Write limit");
        int limit = scanner.nextInt();

        for(int i = 0; i < a.length; i++){
            if(a[i] > limit){
                a[i] = limit;
            }
        }
        for(int i = 0; i < a.length; i++){
            System.out.print(a[i] + " ");
        }
    }
}