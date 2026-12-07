/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.concatenationbetweendifferentdatatypes;

import java.util.Scanner;

/**
 *
 * @author moka
 */
public class ConcatenationBetweenDifferentDataTypes {

    public static void main(String[] args) {
        System.out.println("Concatenation Od String With Different Variables With "
        + "Different Data Types: ");
        Scanner input = new Scanner(System.in);
        System.out.print("Please Enter The Integer Number Is = ");
        int integerNumber = input.nextInt();
        System.out.printf("The Integer Number Is = %d%n", integerNumber);
        System.out.print("Please Enter The Float Number Is = ");
        float floatNumber = input.nextFloat();
        System.out.printf("The Float Number Is = %f%n",floatNumber);
        System.out.print("Please Enter The String Text Is : ");
        String stringText = input.next();
        System.out.printf("The String Text Is = %s%n", stringText);
        System.out.print("Please Enter The Character Is : ");
        char character = input.next().charAt(0);
        System.out.printf("The Character Is : %c%n", character);
        System.out.print("Please Enter The Boolean Value Is : ");
        boolean boolValue = input.nextBoolean();
        System.out.printf("The Boolean Value Is : %b%n", boolValue);
    }
}
