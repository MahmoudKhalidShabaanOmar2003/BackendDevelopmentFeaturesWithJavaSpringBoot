/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.upvotesvsdownvotes;

/**
 *
 * @author moka
 */
public class UpVotesVSDownVotes{
    public static int returnTotalVotes(int totalUpVotes , int totalDownVotes){
        System.out.println("The Total Up Votes Is = "+totalUpVotes);
        System.out.println("The Total Down Votes Is = "+totalDownVotes);
        int totalVotes = totalUpVotes - totalDownVotes;
        System.out.print("The Total Votes Is = ");
        return totalVotes;
    }
    public static void main(String[] args){
        int allVotes = returnTotalVotes(13 , 0);
        System.out.println(allVotes);
    }
}