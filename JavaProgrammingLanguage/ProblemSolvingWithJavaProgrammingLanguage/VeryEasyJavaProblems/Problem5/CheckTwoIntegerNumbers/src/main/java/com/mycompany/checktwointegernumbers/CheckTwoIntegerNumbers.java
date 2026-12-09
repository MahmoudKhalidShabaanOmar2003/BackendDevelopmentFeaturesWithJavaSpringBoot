/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.checktwointegernumbers;

/**
 *
 * @author moka
 */
public class CheckTwoIntegerNumbers{
    public static boolean isSameNums(int fristNum , int secondNum){
        System.out.println("The Frist Number Is = "+fristNum);
        System.out.println("The Second Number Is = "+secondNum);
        System.out.println("The Two Integer Numbers Is Equal: ");
        if(fristNum == secondNum){
            return true;
        }
        else{
            return false;
        }
    }
    public static void main(String[] args){
        boolean checkEquality = isSameNums(10 , 20);
        System.out.println(checkEquality);
    }
}