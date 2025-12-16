package com.manage.realproject.intellij;

public class EvenArray {
    public static void main(String[] args) {
        int sum = 0;
        for (int i = 1; i <= 100; i ++) {
           if(i%2==0){
            sum+=i;
           }
        }
        System.out.println(sum);
    }


    int getEvenSum(){
          int sum = 0;
        for (int i = 2; i <= 100; i += 2) {
            System.out.println(i);
            sum += i;
        }
        System.out.println(sum);

        return sum;
    }
}
