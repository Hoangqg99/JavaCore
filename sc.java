import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;


public class sc {
        public static void main(String[] args) throws IOException {
                /*Scanner sc = new Scanner(System.in);

                System.out.print("Name: ");
                String name = sc.nextLine();

                System.out.print("Age: ");
                int age = sc.nextInt();

                System.out.print("Are you a student?(true/false): ");
                boolean isStudent = sc.nextBoolean();

                if (isStudent){
                        System.out.print(name+ age);
                } else{
                        System.out.print("you are not a student");
                }
                sc.close(); */
                double width=0;
                double height=0;
                double area = 0;
                Scanner sc = new Scanner(System.in);
                System.out.print("Enter width: ");
                width=sc.nextDouble();

                System.out.print("Enter height: ");
                height=sc.nextDouble();
                area=width*height;
                System.out.print("Area: "+area);

                System.out.println("==============================================");
                // BufferedReader vs Scanner
//              Các trường hợp dùng Scanner: hiệu năng thấp


                BufferedReader red = new BufferedReader(new InputStreamReader(System.in));

                System.out.print("Enter price: ");
                int price = Integer.parseInt(red.readLine());

                System.out.println("Enter name: ");
                String name = red.readLine();

                System.out.println("Name: " + name);
                System.out.print("Price: "+price);
        }
}
