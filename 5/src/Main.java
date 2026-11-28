public class Main {
    public static void main(String[] args) {
    int[] a = {10, 25, 45, 99, 15};
    double total = 0;
    double average = 0;
        for(int i = 0; i < a.length; i++){
            total += a[i];
        }
        average = total / a.length;
        System.out.println("total: " + total);
        System.out.println("average: " + average);
    }
}