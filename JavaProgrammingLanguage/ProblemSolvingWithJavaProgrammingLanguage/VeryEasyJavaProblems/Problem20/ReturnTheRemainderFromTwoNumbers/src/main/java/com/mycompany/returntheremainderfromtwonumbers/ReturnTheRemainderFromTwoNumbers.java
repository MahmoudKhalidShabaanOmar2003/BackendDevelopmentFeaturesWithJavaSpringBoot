/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.returntheremainderfromtwonumbers;

/**
 *
 * @author moka
 */
public class ReturnTheRemainderFromTwoNumbers{
    public static int remainderBetweenTwoNumbers(int fristNumber , int secondNumber){
        System.out.println("The Frist Number Is = "+fristNumber);
        System.out.println("The Second Number Is = "+secondNumber);
        int remainderBetweenNums = fristNumber % secondNumber;
        System.out.print("The Remainder Between The Two Numbers Is = ");
        return remainderBetweenNums;
    }
    public static void main(String[] args){
        int result = remainderBetweenTwoNumbers(1 , 3);
        System.out.print(result);
    }
}