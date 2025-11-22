/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.parking;

/**
 *
 * @author admin
 */
import java.util.Scanner;
public class Parking {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char again;
       
        do {            
            String[] slots = {"Empty", "Empty","Empty","Empty", "Empty", "Empty", "Empty"};
            
             int choice;
             
            do {                
                System.out.println("\n===== Parking Slot System =====");
                System.out.println("1.View Parking Slot");
                System.out.println("2.Park a car");
                System.out.println("3.Remove a car");
                System.out.println("4.Exit");
                System.out.println("Enter your choice");
                choice = sc.nextInt();
                
                // view parking
                //eto naman yung lalabas lahat ng parking slot kung may naka parking o wala
                if (choice == 1){
                    System.out.println("\n--- Parking Slot ---");
                    for(int i = 0; i < slots.length; i++ ){
                        System.out.println("Slot" + (i + 1)  + ": " + slots[i]); 
                    }
                }
                // park a car
                else if (choice == 2){
                System.out.println("Enter slot number (1-7) to park: ");
                int slot_num = sc.nextInt();
                //pag hindi mo nalagay yung number dito 1-7 ito yung lalabas
                if (slot_num < 1 || slot_num > 7 ){
                    System.out.println("Invalid slot number");
                }
                //eto naman yung pag may naka parking na d niya papayagan 
                else if (!slots[slot_num - 1 ].equals("Empty")){
                    System.out.println("Slot already occupied!");
                }
                // pag may available na parking slot 
                else {
                    System.out.println("Enter car plate Number");
                    sc.nextLine();
                    String plate = sc.nextLine();
                    slots[slot_num-  1] = plate;
                    System.out.println("Car parked successfully");
                }
                
                }
                //remove car 
                else if (choice == 3 ){
                    System.out.println("Enter slot number (1-7) to park: ");
                    int slot_num = sc.nextInt();
                      //pag hindi mo nalagay yung number dito 1-7 ito yung lalabas
                    if(slot_num < 1 || slot_num > 7) {
                        System.out.println("Invalid slot number.");
                    }
                    //Eto naman pag avaiable yung parking sabay nag remove ka eto lalabas
                    else if (slots[slot_num - 1].equals("Empty")) {
                        System.out.println("Slot is already empty!");
                      }
                    //eto naman pag okay ng nairemove
                    else {
                        slots[slot_num - 1] = "Empty";
                        System.out.println("Car remove successfully!");
                    }                    
                }
                //exit system
                else if(choice == 4){
                    System.out.println("Exiting System...");
                }
                //invalid 
                else {
                    System.out.println("Invalid choice!");
                }
                
                
            } while (choice != 4);
                System.out.println("\nDo you want to run the system again? Y/N: ");
                again = Character.toLowerCase(sc.next().charAt(0));

        } while (again == 'y');
        System.out.println("Thank you for using the Parking System!");
    }
}
