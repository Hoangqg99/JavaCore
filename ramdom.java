import java.util.Random;

public class ramdom {
    public static void main(String[] args){
        Random rd = new Random();
        double number;
        int number1;
        int number2;
        String string;
        boolean isHeads;

        string = rd.toString();
        isHeads=rd.nextBoolean();
        number = rd.nextDouble(1, 100);
        number1 = rd.nextInt(1,1000);
        number2 = rd.nextInt(1,10000);

        if(number+number1+number2>0){
            System.out.println("return > 0");
        }else {
            System.out.println("return < 0");
        }

        System.out.println(isHeads);
        System.out.println(string);
        System.out.println(number);
        System.out.println(number1);
        System.out.println(number2);

    }
}
