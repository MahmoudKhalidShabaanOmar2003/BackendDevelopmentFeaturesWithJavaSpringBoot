/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.converthoursintoseconds;

/**
 *
 * @author moka
 */
public class ConvertHoursIntoSeconds{
    public static int howManySeconds(int totalHours){
        System.out.println("The Total Hours Is = "+totalHours);
        int totalSeconds = totalHours * 60 * 60;
        System.out.print("The Total Seconds Is = ");
        return totalSeconds;
    }
    public static void main(String[] args){
        int seconds = howManySeconds(10);
        System.out.print(seconds);
    }
}