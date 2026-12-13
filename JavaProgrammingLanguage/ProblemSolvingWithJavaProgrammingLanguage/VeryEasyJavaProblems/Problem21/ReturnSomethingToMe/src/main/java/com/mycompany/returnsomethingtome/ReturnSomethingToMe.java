/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.returnsomethingtome;

/**
 *
 * @author moka
 */
public class ReturnSomethingToMe{
    public static String DisplayingSomething(String somethingText){
        System.out.println("The Something Text Is : "+somethingText);
        if(somethingText.isEmpty()){
            return "Please Enter A Valid Text , Do Not Leave This Empty...";
        }
        else{
            return "Something " + somethingText; 
        }
    }
    public static void main(String[] args){
        String result = DisplayingSomething("Is Better Than No Thing...");
        System.out.println(result);
    }
}