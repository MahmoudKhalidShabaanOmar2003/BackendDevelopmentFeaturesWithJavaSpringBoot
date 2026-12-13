/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.namegreeting;

/**
 *
 * @author moka
 */
public class NameGreeting{
    public static String helloName(String userName){
        System.out.println("The User Name Is : "+userName);
        String helloMessage = "Hello " + userName +"!";
        return helloMessage;
    }
    public static void main(String[] args){
        String welcoming = helloName("Gerlad");
        System.out.print(welcoming);
    }
}