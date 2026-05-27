public class loopFor {
    public static void main(String []args) {
        int n = 2;
        int[] arr = {2, 3, 4, 5, 6};
        int tongLe = 0;
        int demChan = 0;

        /*for(int i=0; i <= 10; i++){
           System.out.println(n+"*"+i+"="+n*i);
        }*/

        /*for(int i=0; i<arr.length; i++){
            if(arr[i]%2==0){
                demChan++;
                System.out.print(arr[i]+" ");
            }else{
                tongLe=tongLe+arr[i];
            }
        }
        System.out.println("\n"+demChan);
        System.out.println(tongLe);*/


//        int[] arrInt ={1,2,3,4};
//        for(int i = arrInt.length-1; i>0; i--){
//            System.out.print(arrInt[i]+" ");
//        }

        // Tính tổng đảo kết qủa : 65->56

        int total=0;
        for(int i=0;i<9;i++){
            total+=i;
        }
        System.out.println(total);
        int daoso=0;
        while(total>0){
            int socuoi=total%10;
            daoso=(daoso*10)+socuoi;
            total=total / 10;
        }
        System.out.println(daoso);

    }
}
