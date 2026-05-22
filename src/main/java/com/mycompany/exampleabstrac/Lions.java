/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exampleabstrac;

/**
 *
 * @author HP
 */
public class Lions extends Felines{
    
    @Override
    public  String getScientificName(){
        return "felis silvestris catus";
    }

    @Override
 public  String getSound(){
     return "roaring";
 }
 
 
    @Override
 public  String getFood(){
     return"carnivurus";
     
     
 }
 
    @Override
 public  String getHabitat(){
     return"grassland";
 }
}
