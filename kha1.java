import java.util.Scanner;

public class kha1 {
    static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print(" nhập số nhuyên N: ");
        int n = sc.nextInt();
        if(n <= 0) {
            System.out.println("Số nhập vào không hợp lệ");
        }
        else{
            int tong = 0;
            for(int i = 1; i <= n; i++ ){
                tong = tong + i;
            }
            System.out.println("tổng các số từ 1 đến một số nguyên dương N:" + tong);

        }

    }
}
