/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.returnthenextnumberfromintegerpassed;

/**
 *
 * @author moka
 */

// https://edabit.com/challenge/Qir2pQ2Qp3uwrfJNZ

public class ReturnTheNextNumberFromIntegerPassed{
    public static int nextIntegerNumber(int num){
        System.out.println("The Passed Integer Number Is = "+num);
//        num++;
        ++num;
        System.out.print("The Next Integer Number Is = ");
        return num;
    }
    public static void main(String[] args){
        int result = nextIntegerNumber(9);
        System.out.println(result);
    }
}