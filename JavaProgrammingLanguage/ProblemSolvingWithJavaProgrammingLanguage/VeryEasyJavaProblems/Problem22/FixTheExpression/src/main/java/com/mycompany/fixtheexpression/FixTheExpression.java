/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.fixtheexpression;

/**
 *
 * @author moka
 */
public class FixTheExpression{
    public static boolean isSeven(int number){
        System.out.println("The Number Is = "+number);
        System.out.println("Is Seven: ");
//        if(number == 7){
//            return true;
//        }
//        else{
//            return false;
//        }
          return number == 7;
    }
    public static void main(String[] args){
        boolean checkSeven = isSeven(70);
        System.out.println(checkSeven);
    }
}