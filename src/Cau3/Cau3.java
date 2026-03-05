package Cau3;

import java.util.Scanner;
import java.util.Stack;

public class Cau3 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
         int number;
         number =sc.nextInt();
         if(number<0){
             System.out.println("Lỗi : Không được nhập số âm");
             return ;
         }

        Stack<Integer> arr =new Stack<>();

        while (number>0){
            arr.push(number%2);
            number=number/2;
        }
       // hiển thị kết quả
        for (int i=arr.size();i>=0;i--){
            System.out.print(arr.pop());
        }
    }
}
