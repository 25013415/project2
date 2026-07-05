/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author trevo
 */
import java.util.Scanner;
public class getuserinfo {
    public static void main(String[]args){
    String name;
    int age;
    Scanner inputdevice = new Scanner(System.in);
    System.out.println("enter your name: ");
    name = inputdevice.nextLine();
    System.out.println("enter your age: ");
    age = inputdevice.nextInt();
    
    System.out.print("your name is " + name + " and you are " +age +" years old");
    
    
    
    }
}
