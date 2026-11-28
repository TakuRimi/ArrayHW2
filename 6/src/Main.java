import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] a = new int[6];
        int passed = 0;
        System.out.println("Write 6 scores(0-100)");
        for(int i = 0; i < a.length; i++){
            a[i] = scanner.nextInt();
            if (a[i] >= 60) {
                passed++;
            }
        }
        for(int i = 0; i < a.length; i++){
            System.out.print(a[i]+ " ");
        }
        System.out.println();
        System.out.println("passed: " + passed);
    }
}