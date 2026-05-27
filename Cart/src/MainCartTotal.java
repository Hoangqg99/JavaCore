import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class MainCartTotal {
    public static void main(String[] args){
        List<CartTotal.product> orders = new ArrayList<CartTotal.product>();
        orders.add(new CartTotal.product("tao", 150, 2));
        orders.add(new CartTotal.product("cam", 100, 1));
        orders.add(new CartTotal.product("chanh", 150, 2));

        for(CartTotal.product p:orders){
            System.out.println(p.getName() +" : "+ p.getPrice());
        }

        double total = 0;
        for(CartTotal.product p:orders){
            total +=p.getPrice();
        }
        System.out.println("Total: "+total);


        Scanner sc = new Scanner(System.in);
        System.out.print("Enter giam gia %: ");

        double discountPercentage = sc.nextDouble();
        double newPrice = 0;
        for (CartTotal.product p: orders){
            double discountAmount = p.getPrice()*(discountPercentage/100);
            newPrice += discountAmount;
        }

        System.out.println("Tong don hang duoc giam: " + newPrice);

        double discode = 0.50;
        double maxDiscountAmount = 50000;

        double calculatedDiscount= total * discode;
        double finalDiscount = Math.min(calculatedDiscount, maxDiscountAmount);
        double finalPrice = total-finalDiscount;

        System.out.println("Muc giam theo %: "+discode);
        System.out.println("Muc giam duoc ap dung: "+finalDiscount);
        System.out.print("So tien thanh toan cuoi: "+finalPrice);


//        Giảm giá theo số lượng, Mã giảm giá (Coupon) và Giới hạn số tiền giảm tối đa.
        //Tiền giảm tối đa 30%
    }
}

//tạo ra một biến chức số tiền giảm tối đa là D, P là giá gốc,
// r tỉ giá và dùng hàm min có sẵn trong java để thực hiện
