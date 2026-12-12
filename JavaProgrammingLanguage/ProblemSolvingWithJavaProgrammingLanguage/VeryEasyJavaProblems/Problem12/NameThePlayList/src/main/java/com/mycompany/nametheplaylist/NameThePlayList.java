/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.nametheplaylist;

/**
 *
 * @author moka
 */
public class NameThePlayList{
    public static String makingPlayListName(String mood){
        System.out.print("The Mood Is : "+mood+"\n");
        if((!mood.isEmpty()) && ((mood.length() > 0) && (mood.length() <= 30)) && (Character.isUpperCase(mood.charAt(0)))){
            String playListName = mood + " mix";
            System.out.print("The PlayList Name Is :");
            return playListName;
        }
        else{
            return "Please Enter A Valid Mood To Display The PlayList Name...";
        }
    }
    public static void main(String[] args){
        String result = makingPlayListName("Rainy Day");
        System.out.println(result);
    }
}