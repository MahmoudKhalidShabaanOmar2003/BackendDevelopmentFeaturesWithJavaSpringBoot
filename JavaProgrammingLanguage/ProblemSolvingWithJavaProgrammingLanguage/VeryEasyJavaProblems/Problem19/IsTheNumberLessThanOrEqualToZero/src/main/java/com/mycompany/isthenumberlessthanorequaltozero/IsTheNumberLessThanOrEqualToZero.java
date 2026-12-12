/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.isthenumberlessthanorequaltozero;

/**
 *
 * @author moka
 */
public class IsTheNumberLessThanOrEqualToZero{
    public static boolean checkNumber(int number){
        System.out.println("The Number Is = "+number);
        if(number <= 0){
            System.out.print("Is The Number Less Than Or Equal To Zero Is: ");
            return true;
        }
        else{
            return false;
        }
    }
    public static void main(String[] args){
        boolean result = checkNumber(0);
        System.out.print(result);
    }
}