/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.arethenumbersequal;

/**
 *
 * @author moka
 */
public class AreTheNumbersEqual{
    public static boolean checkEquality(int fristNumber , int secondNumber){
        System.out.println("The Frist Number Is = "+fristNumber);
        System.out.println("The Second Number Is = "+secondNumber);
        System.out.print("Are The Two Numbers Equal Is: ");
        if(fristNumber == secondNumber){
            return true;
        }
        else{
            return false;
        }
    }
    public static void main(String[] args){
        boolean twoNumbersEqual = checkEquality(10 , 10);
        System.out.println(twoNumbersEqual);
    }
}