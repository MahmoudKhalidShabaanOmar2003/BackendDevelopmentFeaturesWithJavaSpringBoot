/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.twoplayershasjoined;

/**
 *
 * @author moka
 */
public class TwoPlayersHasJoined{
    public static String checkPlayerJoin(String PlayerName){
        System.out.println("The Player Name Is : "+PlayerName);
        System.out.println("Check The Player Join Is : ");
        if((PlayerName.length() > 0) && (PlayerName.length() <= 20) && (PlayerName.matches("[a-zA-Z0-9_]+"))){
            return PlayerName+" Has Joined...";
        }
        else{
            return PlayerName+" Has Not Joined...";
        }
    }
    public static void main(String[] args){
        String result = checkPlayerJoin("Mahmoud_123_098");
        System.out.println(result);
    }
}