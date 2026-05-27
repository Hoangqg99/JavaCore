import java.io.Serializable;

public class HelloWorld{

    public static void main(String[] args) {

        /*int age = 12;
        String name = "Hello";
        double salary = 12.000;
        double temperature = -12.5;

        char garde = 'A';
        char currency = '$';

        boolean isStudent = true;
        boolean forSale = false;

        if(isStudent){
            System.out.print("You are a student");
        }
        */
//
//        String name = "Hoaqg99";
//        String code = "24324";
//        String food = "bluee";
//        String email = "nguyenduyhoang160804@gmail.com";
//        String car = "murtang";
//
//        System.out.println("Name: "+ name +" "+ " " + "code: " + code +"\n"+ "food: "+ food);

        int a=10;
        int b=20;
        int c=30;
        int result;
        Serializable min;
       /* System.out.println("a++: "+ (a++));
        System.out.println("++a"+ (+a));
        System.out.println("b--:"+ (--b));
        System.out.println("--b:"+ (b--));*/

//        result=((a>b)?(a>c)?a:c: (b>c)?b:c);
//        System.out.println(result);

//            min=((a>b)?(a>c)?b:c:(b>c)?b:a);
            min=((a<b)?((a<c)?a:c):(b<c)?b:c);
            System.out.print(min);

        int total=1200;
        int discount=(total>1000)?10:0;
        System.out.println("discounnt: "+discount+"%");

//        System.out.println(discount instanceof String);

//        boolean ischeck = !(true&&false);
        boolean isCheck = (a > b) || (b > c);
        System.out.print(isCheck);

    }

}
