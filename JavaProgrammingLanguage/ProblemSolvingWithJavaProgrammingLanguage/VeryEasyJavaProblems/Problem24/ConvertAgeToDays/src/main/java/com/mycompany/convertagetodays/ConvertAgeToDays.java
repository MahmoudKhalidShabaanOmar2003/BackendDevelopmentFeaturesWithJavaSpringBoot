/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.convertagetodays;

/**
 *
 * @author moka
 */
public class ConvertAgeToDays{
    public static int calculateAge(int userAgeInYears){
        if(userAgeInYears > 0){
           System.out.println("The User Age In Years Is = "+userAgeInYears);
           int userAgeInDays = userAgeInYears * 365;
           System.out.print("The User Age In Days Is = ");
           return userAgeInDays;
        }        
        else{
            System.out.print("Please Enter A Valid User Age In Years ,\nBecause Your Entered User Age In Years Is = ");
            return userAgeInYears;
        }
    }
    public static void main(String[] args){
        int years = calculateAge(-65);
        System.out.print(years);
    }
}