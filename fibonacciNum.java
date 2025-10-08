class fibonacciNum{
   public static int returnNum(int n){
        if(n == 0 || n == 1)return n;
        return returnNum(n-1) + returnNum(n-2);
    }
    public static void main(String[] args) {
        int n = 6;
        System.out.println(returnNum(n));
    }
    
}