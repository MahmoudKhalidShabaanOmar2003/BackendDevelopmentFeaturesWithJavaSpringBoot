/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.displayingtrainglearea;

/**
 *
 * @author moka
 */
public class DisplayingTraingleArea{
    public static float returnTraingleArea(int traingleBase , int TraingleHeight){
        System.out.println("The Traingle Base Is = "+traingleBase);
        System.out.println("The Traingle Height Is = "+TraingleHeight);
        if(traingleBase > 0 && TraingleHeight > 0){
            float traingleArea = (traingleBase * TraingleHeight) / 2;
            System.out.print("The Traingle Area Is = ");
            return traingleArea;
        }
        else{
            System.out.println("Please Enter A Valid Traingle Base , And Traingle Height");
            System.out.print("The Traingle Base Is = "+traingleBase+", \nThe Traingle Height Is = ");
            return TraingleHeight;
        }
    }
    public static void main(String[] args){
        float result = returnTraingleArea(3 , -2);
        System.out.print(result);
    }
}