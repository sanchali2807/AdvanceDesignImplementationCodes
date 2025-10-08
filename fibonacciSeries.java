public class fibonacciSeries {
    public static void returnSeries(int n){
        if(n == 0)return;
        // System.out.println(n);


        returnSeries(n-1);
    }
    public static void main(String[] args) {
        int n = 5;
       returnSeries(n);
    }
}
