/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.acceptingdifferentinputswithdifferentdatatypes;

/**
 *
 * @author moka
 */
import java.util.Scanner;
public class AcceptingDifferentInputsWithDifferentDataTypes {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please Enter The Integer Number Is = ");
        int integerNumber = input.nextInt();
        System.out.println("The Integer Number Is = "+integerNumber);
        System.out.print("Please Enter The Float Number Is = ");
        float floatNumber = input.nextFloat();
        System.out.println("The Float Number Is = "+floatNumber);
        System.out.print("Please Enter The Double Number Is = ");
        double doubleNumber = input.nextDouble();
        System.out.println("The Double Number Is = "+doubleNumber);
        System.out.print("Please Enter The String Text Is : ");
        String stringText = input.next();
        System.out.println("The String Text Is : "+stringText);
        System.out.print("Please Enter The Character Is : ");
        char character = input.next().charAt(0);
        System.out.println("The Character Is : "+character);
    }
}
