/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.retryorstop;

/**
 *
 * @author moka
 */
public class RetryOrStop{
    public static boolean shouldRetry(boolean failedStatus , int attempts , int limits){
        System.out.println("The Failed Is : "+failedStatus);
        System.out.println("The Limits Is = "+limits);
        System.out.println("The Attempts Is = "+attempts);
        if(((attempts >= 1) && (attempts <= 10)) && ((limits >= 1) && (limits <= 10))){
            if((failedStatus == true) && (attempts < limits)){
                System.out.print("Should Retry ");
                return true;
            }
            else{
//                System.out.
                return false;
            }
        }
        else{
            System.out.print("Should Retry ");
            return false;
        }
    }
    public static void main(String[] args){
        boolean result = shouldRetry(true , 2 , 3);
        System.out.print(result);
    }
}