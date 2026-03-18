//Nandipha Mnaba

package com.mycompany.icetask5;


public class IceTask5 {

    
    public static void main(String[] args) {
        
    
        int number = 15;
        if (number > 10) {
            System.out.println("Number is greater than 10");
        }

        
        int mark = 45;
        if (mark >= 50) {
            System.out.println("You passed the exam");
        } else {
            System.out.println("You failed the exam");
        }

        
        int age = 20;
        if (age >= 18) {
            System.out.println("You are eligible to vote");
            System.out.println("Please proceed to registration");
            System.out.println("Bring your ID document");
        }

        
        int driverAge = 20;
        boolean hasLicense = false;

        if (driverAge >= 18) {
            if (hasLicense) {
                System.out.println("You are allowed to drive");
            } else {
                System.out.println("You need a driver's license");
            }
        } else {
            System.out.println("You are too young to drive");
        }
    }
}
    
