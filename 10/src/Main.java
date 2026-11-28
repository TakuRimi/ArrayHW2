public class Main {
    public static void main(String[] args) {
        int[][] a = {
                {1,2,3,7},
                {4,2,9,5},
                {7,8,5,6}
        };

        for(int i = 0; i < a.length; i++){
            int max = a[i][0];

            for(int j = 0; j < a[i].length; j++){
                 if(a[i][j]> max){
                     max = a[i][j];
                 }

            }

            System.out.println("max in row " + i + ": " + max);
        }
    }
}