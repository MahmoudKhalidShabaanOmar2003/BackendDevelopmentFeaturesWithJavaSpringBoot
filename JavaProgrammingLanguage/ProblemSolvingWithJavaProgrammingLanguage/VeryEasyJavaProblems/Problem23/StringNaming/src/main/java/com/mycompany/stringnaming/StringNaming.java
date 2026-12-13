/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.stringnaming;

/**
 *
 * @author moka
 */
public class StringNaming{
    public static String displayingStringName(String userName){
        System.out.println("The User Name Is : "+userName);
        String ED = "Edabit";
        String result = userName + ED;
//        return userName+"Edabit";
        return result;
    }
    public static void main(String[] args){
        String displayingName = displayingStringName("Mubashir");
        System.out.println(displayingName);
    }
}