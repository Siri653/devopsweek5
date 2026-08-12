public class Factorial{
    public static int cal(int n){
        int fact=1;
        for(int i=1;i<=n;i++){
            fact=fact*i;
        }
        return fact;
    }
    public static void main(String[] args) {
        //Factorial f=new Factorial();
        int n=5;
        int res=Factorial.cal(n);
        System.out.println("Factorial Program");
        System.out.println("Factorial of "+n + "="+ res);
    }
}