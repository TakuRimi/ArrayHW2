import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] a = {1, 2, 4, 7, 8, 2, 9, 6};
        boolean found = false;
        System.out.println("Write number");
        int num = scanner.nextInt();
        for(int i = 0; i < a.length; i++){
            if(num == a[i]){
                System.out.println("Index: " + i);
                found = true;
                break;
            }
        }
        if(found == false){
            System.out.println("Not found");
        }
    }
}