/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package animalarray;

import javax.swing.JOptionPane;

/**
 *
 * @author Contributor
 */
public class AnimalArray {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String animaltype = "";
        String[] AnimalArray = new String[5];
        AnimalArray[0] = "cat";
        AnimalArray[1] = "Dog";
        AnimalArray[2] = "Sheep";
        AnimalArray[3] = "Horse";
        AnimalArray[4] = "Chicken";

        /*    for (int i = 0; i < 4; i++) {
                System.out.println(AnimalArray[i]);
        }
         */
        int i = 0;

        String input = JOptionPane.showInputDialog("Enter a animal name");

        switch (input) {
            case "cat":
                System.out.println("Array contains animal");
                break;
            case "Dog":
                System.out.println("Array contains animal");
                break;
            case "Sheep":
                System.out.println("Array contains animal");
                break;
            case "Horse":
                System.out.println("Array contains animal");
                break;
            case "Chicken":
                System.out.println("Array contains animal");
                break;
            default:
                System.out.println("Animal not found");
                break;

        }

    }

}
