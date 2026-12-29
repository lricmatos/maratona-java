package estruturasdecontrole;

public class MaiorDeTres {
    public static void main(String[] args) {
        int a = 90;
        int b = 8;
        int c = 20;
        int maiorNum = a;
        if (b>maiorNum){
            maiorNum = b;
        }
        if (c>maiorNum) {
            maiorNum = c;
        }
        System.out.println(maiorNum);
    }
}
