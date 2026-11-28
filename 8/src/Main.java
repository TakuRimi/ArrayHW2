public class Main {
    public static void main(String[] args) {
        int[] a = {1, 78, 46, 7, 101, 28};
        int[] a2 = {30, 22, 8, 7, 101, 578};
        int matches = 0;

        for(int i = 0; i < a.length; i++){
            if(a[i] == a2[i]){
                matches++;
            }
        }
        System.out.println("matches: " + matches);
    }
}