import java.util.Scanner;

public class statement {
    public static int calcuateSum(int num1, int num2){
        int sum=0;
        sum=num1+num2;
        return sum;
}
    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);
        System.out.println("A: ");
        int num1=sc.nextInt();

        System.out.println("B: ");
        int num2=sc.nextInt();

        int result=calcuateSum(num1,num2);
        System.out.print(result);

        /* Scanner sc = new Scanner(System.in);

        System.out.println("Enter the name: ");
        String name = sc.nextLine();

        System.out.println("Enter the age: ");
        int age = sc.nextInt();

        System.out.println("Are you a student (true/false)?: ");
        boolean isStudent = sc.nextBoolean();

        //group1
        if(name.isEmpty()){
            System.out.println("You didn't enter your name");
        } else {
            System.out.println("Hello" + name);
        }


        //group2

        if(age > 18){
            System.out.println("You are an adult");
        }
        else if(age < 0){
            System.out.println("you haven't been born yet!");
        }else if(age == 0){
            System.out.println("You are a baby");
        }
        else{
            System.out.println("You are an child");
        }


        //group 3
        if(isStudent == true){
            System.out.println("You are a student");
        }else{
            System.out.println("You are not a student");
        }
        sc.close();
         */

        /*Scanner sc = new Scanner(System.in);
        System.out.print("a: ");
        int a = sc.nextInt();

        switch(a){
            case 1:
                System.out.print("1");
                break;
            case 2:
                System.out.print("2");
                break;
            case 3:
                System.out.print("3");
                break;
            case 20:
                System.out.print("20");
                break;
        } */

        /*String day = "Monday";
        int freeTime = 45;
        switch(day){
            case "Monday":
                if(freeTime >= 60){
                    System.out.print("Barbell Bench Press");
                }else{
                    System.out.print("Push-up");
                }
                break;
            case "Tuesday":
                break;
        }*/

       /* String memberRole = "Member";
        int TotalAmount = 450;
        int shippingFee= 0;
        switch (memberRole){
            case "Vip":
                shippingFee = 0;
                break;
            case "Member":
                if(TotalAmount >= 500){
                    shippingFee = 0;
                }else{
                    shippingFee = 30;
                }
                break;
            case "Guest":
                shippingFee = 50;
                break;
            default:
                System.out.print("Not menber");
        }
        System.out.print("Shipping Fee: "+ shippingFee);
*/

        /*int discount = 0;
        String category = "Ao";
        int quantity = 4;
        switch(category){
            case "Ao":
                if(quantity >= 3){
                    discount = 50;
                }else {
                    discount = 5;
                }
                break;
            case "Quan":
                if(quantity > 2){
                    discount = 15;
                } else {
                    discount = 0;
                }
                break;
            case "Phu_Kien":
                discount = 30;
                break;
            default:
                System.out.print("not any");
        }
        System.out.print("Discount: "+ discount+"%");
*/
    }

}
