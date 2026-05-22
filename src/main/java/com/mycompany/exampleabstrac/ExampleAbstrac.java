/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.exampleabstrac;

/**
 *
 * @author HP
 */
public class ExampleAbstrac {

    public static void main(String[] args) {
        Animal animalOne = new Cats ();
        Animal animalTwo = new Lions ();
        Animal animalThree = new Wolves ();
        Animal animalFour = new Dogs ();
        
      Animal [] animals = new Animal[4];
      animals [0]= animalOne;
      animals [1]= animalTwo;
      animals [2]= animalThree;
      animals [3]= animalFour;
      
        for (int i = 0; i < animals.length; i++) {
         System.out.println("nombre cientifico:"+animals[i].getScientificName());
          System.out.println("sonido:"+animals[i].getSound());
          System.out.println("alimentos:"+animals[i].getFood());
          System.out.println("habitat"+animals[i].getHabitat());

            
        }
      
      
      
      
    }
}
