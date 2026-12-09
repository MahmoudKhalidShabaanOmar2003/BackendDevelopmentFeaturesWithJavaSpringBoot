/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.powercalculator;

/**
 *
 * @author moka
 */
public class PowerCalculator{
    public static int DisplayingPower(int voltage , int current){
        System.out.println("The Total Voltage Is = "+voltage);
        System.out.println("The Current Is = "+current);
        int power = voltage * current;
        System.out.print("The Power Is = ");
        return power;
    }
    public static void main(String[] args){
        int returnPower = DisplayingPower(230 , 10);
        System.out.println(returnPower);
    }
}