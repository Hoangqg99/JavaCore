
public class CartTotal {
    public static class product{
        public String name;
        public double price;
        public int quantity;
        public int discode;

        public product(String name, double price, int quantity){
            this.name=name;
            this.price=price;
            this.quantity=quantity;
        }

        public String getName(){
            return this.name;
        }

        public double getPrice(){
            return this.price*this.quantity;
        }

//        public double getDiscount(){
//            if((this.price*this.quantity) > getPrice()){
//
//            }
//            return 0;
//        }

    }

}
