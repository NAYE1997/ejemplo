/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exampleabstrac;

/**
 *
 * @author HP
 */
public class Dogs extends Canids{
    
    @Override
    public  String getScientificName(){
        return "canis lupus familiaris";
    }

    @Override
 public  String getSound(){
     return "barking";
 }
 
 
    @Override
 public  String getFood(){
     return"carnivurus";
     
     
 }
 
    @Override
 public  String getHabitat(){
     return"domestic";
 
 }

    
}
