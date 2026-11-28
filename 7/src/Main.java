public class Main {
    public static void main(String[] args) {

        int[] a = {1, 2, 4, 7, 11, 28};
        int[] a2 = new int[6];

        for(int i = 0; i < a.length; i++){
            a2[i] = a[i] * 2;
        }

        for(int i = 0; i < a.length; i++){
            System.out.print(a[i]+ " ");
        }
        System.out.println();

        for(int i = 0; i < a.length; i++){
            System.out.print(a2[i]+ " ");
        }
    }
}