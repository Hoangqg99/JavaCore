public class static_Instance {
    //khai báo instance
    String instanceVar=" ";
    //khai báo static
    static int staticVar=30;
    // --- KHAI BÁO PHƯƠNG THỨC STATIC ---
    // Cấu trúc: [Phạm vi] static [Kiểu trả về] [Tên hàm]()
    public static void staticMethod(){
        System.out.println("staticMethod: ");
        System.out.println(staticVar);
    }
    // --- KHAI BÁO PHƯƠNG THỨC INSTANCE ---
    // Cấu trúc: [Phạm vi] [Kiểu trả về] [Tên hàm]()
    public void instanceMethod(String instanceVar){
        System.out.println("instanceMethod: ");
        this.instanceVar=instanceVar;
    }

    int inVar=100;
    public void inVarFub(int Var){
        this.inVar=Var;
        System.out.println(Var);
    }
    public static void main(String[] args){
        // Gọi thẳng luôn, KHÔNG cần dùng chữ 'new'
        staticMethod();

        // CÁCH GỌI PHƯƠNG THỨC INSTANCE
        // Cấu trúc:
        // 1. TenClass tenDoiTuong = new TenClass();
        // 2. tenDoiTuong.tenPhuongThuc();
        static_Instance obj = new static_Instance();
//        obj.instanceMethod("INSTANCE");
//        System.out.println(obj.instanceVar);

        obj.inVarFub(obj.inVar);
    }




}
