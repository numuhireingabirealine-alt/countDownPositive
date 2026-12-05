/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.student.questio1;

/**
 *
 * @author PC
 */
import java.util.Scanner;

public class Questio1 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        while (number >= 0) {
            System.out.println(number);
            number--;
        }
    }
}
