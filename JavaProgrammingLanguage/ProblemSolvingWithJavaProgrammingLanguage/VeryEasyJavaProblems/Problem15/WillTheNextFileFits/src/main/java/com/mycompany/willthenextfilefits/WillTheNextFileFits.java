/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.willthenextfilefits;

/**
 *
 * @author moka
 */
public class WillTheNextFileFits{
    public static boolean checkNextFileFits(int capacity , int sized , int used){
        System.out.println("The Total Capacity Is = "+capacity);
        System.out.println("The Total Size Is = "+sized);
        System.out.println("The Total Use Is = "+used);
        int totalOfSizedUsed = sized + used;
        System.out.println("The Total Of Sized , And Used Is = "+totalOfSizedUsed);
        if((capacity >= 0 && capacity <= 1000) && (sized >= 0 && sized <= 1000) && (used >= 0 && used <= 1000)){
           if((capacity > totalOfSizedUsed) || (capacity == totalOfSizedUsed)){
               System.out.print("The Next File Will Fit: ");
               return true;
              }
           else{
               System.out.println("The Next File Will Fit: ");
               return false;
           }
        }
        else{
            System.out.println("Please Enter A Valid Capacity , A Valid Sized , And Finally A Valid Used...");
            return false;
        }
    }
    public static void main(String[] args){
        boolean result = checkNextFileFits(100 , 70 , 20);
        System.out.print(result);
    }
}