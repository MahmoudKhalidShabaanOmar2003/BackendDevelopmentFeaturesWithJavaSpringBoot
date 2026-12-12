/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.returnonemoreencore;

/**
 *
 * @author moka
 */
public class ReturnOneMoreEncore{
    public static int displayingTotalEncors(int totalSongs){
        System.out.println("The Total Songs Is = "+totalSongs);
        if((totalSongs >= 0) && (totalSongs <= 100)){
            int totalEncors = totalSongs + 1;
            System.out.print("The Total Encors Is = ");
            return totalEncors;
        }
        else{
            System.out.print("Please Enter A Valid Total Songs To Get The Total Encors , Because The Total Songs Is = ");
            return totalSongs;
        }
    }
    public static void main(String[] args){
        int result = displayingTotalEncors(101);
        System.out.print(result);
    }
}