/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.returnmaximumedgeoftraingle;

/**
 *
 * @author moka
 */
public class ReturnMaximumEdgeOfTraingle{
    public static int displayingMaximumTraingleEdge(int fristSideLength , int secondSideLength){
        System.out.println("The Frist Side Length Is = "+fristSideLength);
        System.out.println("The Second Side Length Is = "+secondSideLength);
        if(fristSideLength > 0 && secondSideLength > 0){
            int maximumTraingleEdge = fristSideLength + secondSideLength - 1;
            System.out.print("The Maximum Traingle Edge Is = ");
            return maximumTraingleEdge;
        }
        else{
            System.out.print("Please Enter A Valid Side Traingle Lengths");
            System.out.println("The Frist Traingle Side Length Is = "+fristSideLength+"\n, And The Second Side Length Is = ");
            return secondSideLength;
        }
    }
    public static void main(String[] args){
        int result = displayingMaximumTraingleEdge(10 , 29);
        System.out.print(result);
    }
    
}