/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.hashtagcreator;

/**
 *
 * @author moka
 */
public class HashtagCreator{
    public static String MakesItsHashTag(String userName){
        System.out.println("The User Name Is : "+userName);
        String HashTagText = "#" + userName;
        if(userName.contains(" ") || userName.length() >= 20 || userName.length() == 0){
            System.out.println("There Is No HashTag Text Because The User Name Is :");
            return userName;
        }
        else{
            System.out.println("The HashTag Text Is : ");
            return HashTagText;
        }
    }
    public static void main(String[] args){
        String hashTagMessage = MakesItsHashTag("Mahmo ud");
        System.out.println(hashTagMessage);
    }
}