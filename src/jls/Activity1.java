package jls;

import java.util.Scanner;


public class Activity1 {
 
    public void nameGreetings(){
   
   Scanner sc = new Scanner(System.in);
   String name;
    int byear;
     System.out.print("Enter your name:");
     name = sc.nextLine();
     System.out.print("Enter your birth year:");
     byear = sc.nextInt();
   
     System.out.println("Greetings"+name+"\nyour age is:"+(2026-byear));
    }
}