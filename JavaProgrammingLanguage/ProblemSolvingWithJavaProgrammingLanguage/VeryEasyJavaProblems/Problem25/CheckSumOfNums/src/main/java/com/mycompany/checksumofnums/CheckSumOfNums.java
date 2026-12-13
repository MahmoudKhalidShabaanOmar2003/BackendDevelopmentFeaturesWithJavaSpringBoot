/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.checksumofnums;

/**
 *
 * @author moka
 */
public class CheckSumOfNums{
    public static boolean sumIsLessThan100(int fristNumber , int secondNumber){
        System.out.println("The Frist Number Is = "+fristNumber);
        System.out.println("The Second Number Is = "+secondNumber);
        int sumOfTwoNums = fristNumber + secondNumber;
        System.out.print("The Sum Of The Two Numbers Is = "+sumOfTwoNums+"\n");
        System.out.print("The Sum Of The Two Numbers Is Less Than 100 Is: ");
        if(sumOfTwoNums < 100){
            return true;
        }
        else{
            return false;
        }
    }
    public static void main(String[] args){
        boolean checkSumOfTwoNums = sumIsLessThan100(77 , 3);
        System.out.println(checkSumOfTwoNums);
    }
}