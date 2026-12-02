package com.chesslab;
public class Player{
private String name;
private String username;
private int rating;

private static  int totalPlayers = 0;
 
public  Player(String name,String username,int rating){

    if(name==null||name.isBlank()){
     throw new IllegalArgumentException("Name cann't be empty");
     
  }

     if(username==null||username.isBlank()){
         throw new IllegalArgumentException("username can't be empty");
     
  }
 
   
    if(rating<0){
        throw new IllegalArgumentException("Invalid rating");
     
    }

    this.name=name;
    this.username=username;
    this.rating =rating;
    totalPlayers++;
       
 }
 public void displayInfo(){
    System.out.println("Player Information");
    System.out.println("Name: "+name);
    System.out.println("username : "+username);
    System.out.println("Rating : "+rating);

 }
 public String getName(){
    return name;
 }
 public String getUsername(){
    return username;
 }
 public int getRating(){
    return rating;
 }
 public void setName(String name){
    if(name==null||name.isBlank()){
      throw new IllegalArgumentException("Name cann't be empty or null");
    }
    this.name=name;
 }
 public static int  getTotalPlayers(){
     return totalPlayers;
 }
 public void updatePlayerRating(int rating){
       if(rating<0){
        throw new IllegalArgumentException("Invalid rating");
       }
       this.rating =rating;
 }
}