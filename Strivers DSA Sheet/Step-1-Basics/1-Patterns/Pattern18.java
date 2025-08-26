public class Pattern18{
    public static void main(String[] args){
        int n = 5;

        for(int i = 0; i <= n-1; i++){
            for(char ch = (char)(int)('A'+n-1-i); ch <= (char)(int)('A'+n-1) ; ch++){
                System.out.print(ch);
            }
            System.out.println();
        }
    }
}