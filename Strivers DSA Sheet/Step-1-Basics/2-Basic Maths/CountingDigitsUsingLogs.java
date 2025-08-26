public class CountingDigitsUsingLogs{
    public static void main(String[] args){
        int n = 1234;

        int count = (int)(Math.log10(n) + 1);
        System.out.println(count);
    }
}