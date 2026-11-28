public class Main {
    public static void main(String[] args) {
            int[] a = {1, 2, 4, 7, 8, 2, 9, 10};
            int sum = 0;
            for(int i = 1; i < a.length; i += 2){
                    sum += a[i];
            }
            System.out.println(sum);
    }
}