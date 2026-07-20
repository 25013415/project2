/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.project3;

/**
 *
 * @author trevo
 */
import java.util.Scanner;
public class Project3 {

    public static void main(String[] args) {
        Scanner inputdevice = new Scanner(System.in);
        String name;
        int age;
        System.out.print("enter you name: ");
        name = inputdevice.nextLine();
        
        System.out.print("how old are you: ");
        age = inputdevice.nextInt();
        
        happybirthday(name,age);
        
        happybirthday(name,age);
        
        happybirthday(name,age);
        
        happybirthday(name,age);
        
        happybirthday(name,age);
        
    }
    static void happybirthday(String name,int age){
    System.out.println("Happybirth dear "+name);
    System.out.println("happy birthday to you");
    System.out.println("you are "+age +" old now");
    System.out.println("you are "+age +" old now");
    System.out.println("hip hip hooray");
    
    
    }
}
