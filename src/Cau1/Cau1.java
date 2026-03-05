package Cau1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Cau1 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        List<Double> list = new ArrayList<>() ;

        int n;
        n=sc.nextInt();

        if(n<=0){
            System.out.println("Lỗi số lượng phần tử không hợp lệ");
            return;
        }
        for(int i=0 ;i<n;i++){
            Double a;
            a= sc.nextDouble();
            list.add(a);
        }
        System.out.println(list);

        Double tb;
        Double min =0.0;
        Double max =0.0;
        int numberDayMax =1 ;
        int numberDayMin =1;
        int numberDay=0;
        Double sum=0.0;
        int check =0;

        // Cộng tổng
       for (Double i: list){
           sum =sum+i;
       }
       // Tính trung bình
      tb=sum/n;
       // số ngày vượt trung bình
       for (Double i : list){
           if(i>tb){
               numberDay++;
           }
       }
       // Tìm max
        for (Double i : list){
            if(check==0){
                max =i;
            }

            check++;
            if(check > 0){
                if(i>max){
                    max=i;
                }
            }
        }
         int check1=0;
        // Tìm min
        for (Double i : list){
            if(check1==0){
                min =i;
            }

            check1++;
            if(check1 > 0){
                if(min>i){
                    min=i;
                }
            }
        }
        // Tìm ngày max
        check=0;
        for (Double i :list){
            if(i==max){
                check++;
            }
            if(check==0){
                numberDayMax++;
            }
        }
        // Tìm ngày min
        check=0;
        for (Double i :list){
            if(i==min){
                check++;
            }
            if(check==0){
                numberDayMin++;
            }
        }

        // Hiện thị kết quả
        System.out.println("Tổng chi tiêu: "+sum);
       System.out.println("Chi tiêu nhiều nhất: "+max +" (Ngày " + numberDayMax+ ")");
       System.out.println("Chi tiêu thấp nhất: "+min +" (Ngày " + numberDayMin+ ")");
       System.out.println("Trung bình / ngày: " +tb);
       System.out.println("Số ngày vượt trung bình: "+numberDay);

    }
}
