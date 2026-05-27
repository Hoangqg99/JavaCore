public class BankAccount {
    String owner;
    double balance; // Số dư của từng người

    // Constructor khởi tạo tài khoản
    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    // Hàm chuyển tiền (Instance vs Instance)
    public void transfer(BankAccount receiver, double amount) {
        if (this.balance >= amount) {
            this.balance = this.balance - amount;         // Trừ tiền người gửi (this)
            receiver.balance = receiver.balance + amount; // Cộng tiền người nhận (receiver)

            System.out.println("✅ GIAO DỊCH THÀNH CÔNG: " + this.owner + " đã chuyển " + amount + " cho " + receiver.owner);
        } else {
            System.out.println("❌ GIAO DỊCH THẤT BẠI: " + this.owner + " không đủ tiền trong tài khoản!");
        }
    }

    // Hàm in thông tin tài khoản
    public void displayInfo() {
        System.out.println("Tài khoản: " + this.owner + " | Số dư: " + this.balance);
    }

    // ==========================================
    // FILE MAIN ĐỂ CHẠY CHƯƠNG TRÌNH
    // ==========================================
    public static void main(String[] args) {
        // 1. Tạo 2 instances (2 đối tượng khách hàng độc lập)
        BankAccount accNam = new BankAccount("Nam", 50000);
        BankAccount accLan = new BankAccount("Lan", 10000);

        System.out.println("--- TRƯỚC KHI CHUYỂN TIỀN ---");
        accNam.displayInfo();
        accLan.displayInfo();
        System.out.println("-----------------------------\n");

        // 2. Kịch bản 1: Nam chuyển cho Lan 20.000
        // Lúc này: 'this' sẽ là accNam, 'receiver' sẽ là accLan
        accNam.transfer(accLan, 20000);

        System.out.println("\n--- SAU KHI NAM CHUYỂN TIỀN ---");
        accNam.displayInfo(); // Nam sẽ còn 30.000
        accLan.displayInfo(); // Lan sẽ lên 30.000
        System.out.println("-----------------------------\n");

        // 3. Kịch bản 2: Lan cố gắng chuyển ngược lại cho Nam 50.000 (Sẽ báo lỗi vì không đủ tiền)
        // Lúc này: 'this' sẽ là accLan, 'receiver' sẽ là accNam
        accLan.transfer(accNam, 50000);
    }
}