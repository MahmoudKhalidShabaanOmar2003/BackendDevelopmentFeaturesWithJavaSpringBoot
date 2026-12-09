/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.findrectangleperimeter;

/**
 *
 * @author moka
 */
public class FindRectanglePerimeter{
    public static int returnPerimeter(int rectangleLength , int rectangleWidth){
        System.out.println("The Rectangle Length Is = "+rectangleLength);
        System.out.println("The Rectangle Width Is = "+rectangleWidth);
        int perimeter = 2 * (rectangleLength + rectangleWidth);
        System.out.print("The Rectangle Perimeter Is = ");
        return perimeter;
    }
    public static void main(String[] args){
        int displayingPerimeter = returnPerimeter(6 , 7);
        System.out.print(displayingPerimeter);
    }
}