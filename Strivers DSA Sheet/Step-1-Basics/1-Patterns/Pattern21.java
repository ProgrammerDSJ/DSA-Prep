public class Pattern21{
    public static void main(String[] args){
        int n = 5;

        for(int i = 0; i <= n; i++){
            if(i == 0 || i == n){
                for(int j = 0; j <= n; j++){
                    System.out.print("*");
                }
            }
            else{
                System.out.print("*");
                for(int j = 0; j <= n-2; j++){
                    System.out.print(" ");
                }
                System.out.print("*");
            }
            System.out.println();
        }
    }
}