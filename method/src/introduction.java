public class introduction {

   /* public, private, protected, default
   max->method name
   int x, int y, String x,...-> parameter list
   void:int
   public int max(int x, int y){
        //body
    }*/

    /*public void printMess(){
        System.out.print("Hello");
    }*/

    void d(){
        double d=10;
        System.out.println("d");

    }

    public static void c(){
        double c=10;
        System.out.println("c");

    }
    public static void a(){
        double c=10;
        c();
        System.out.println("a");

    }

    public static void b(){
        double c=10;
        introduction obj = new introduction();
        obj.d();
        System.out.println("b");

    }

    public int multiply(int a, int b){
        return a*b;
    }

    public double multiply(double a, double b){
        return a+b;
    }

    public long multiply(long a, long b){
        return a-b;
    }

    static int a = 40;
    int b = 30;
    public static void simpleDisplay(){
        System.out.print(a);
//        System.out.print(b);
    }
    public static void main(String[] args){
        introduction obj = new introduction();
//        obj.printMess();
        /*a();
        b();
        int intMultiply =obj.multiply(3,4);
        System.out.println(intMultiply);

        double doubMultiply =obj.multiply(2.0,3.0);
        System.out.println(doubMultiply);

        long longMultiply =obj.multiply(3,4);
        System.out.println(longMultiply);*/

        introduction.simpleDisplay();


    }
}
