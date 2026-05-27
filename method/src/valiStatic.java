public class valiStatic {
    static String schoolName="BKHN";
    static int totalStudent=0;

    String name;
    int age;

    // Hàm khỏi tạo(Constructor) - tên giống hàm khởi tạo, không có dữ liệu trả về
    public valiStatic(String studentName, int studentAge){
        name=studentName;
        age=studentAge;
        totalStudent++;
    }

    void info(){
        System.out.println("Name: "+name+", Age: "+age+", School: "+ schoolName);
    }


    public static void main(String[] args){
        valiStatic s1=new valiStatic("Nam", 20);
        valiStatic s2=new valiStatic("Phuong", 10);

        s1.info();
        s2.info();
        System.out.println("total:"+totalStudent);
    }

}
