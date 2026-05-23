package org.example;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Locale;

public class Room {

    private int id;
    private int floor;
    private int capacity;
    private String type;
    private String description;
    private double price;
//    boolean avaible;
    private ArrayList<String> reversedDates;

    public Room( int id, int floor, int capacity, String type, String description, double price){
        this.id = id;
        this.floor= floor;
        this.capacity = capacity;
        this.type = type;
        this.description = description;
        this.price = price;
//        this.avaible = avaible;
        reversedDates = new ArrayList<>();
    }

    public Room(){
        reversedDates = new ArrayList<>();
    }

    public int getId(){
        return id;
    }

    public int getFloor(){
        return floor;
    }

    public int getCapacity(){
        return capacity;
    }

    public String getType(){
        return type;
    }

    public String getDescription(){
        return description;
    }

    public double getPrice(){
        return price;
    }

//    public boolean isAvaible(){
//        return avaible;
//    }

    public void setId(int id){
        this.id = id;
    }

    public void setFloor(int floor)
    {
        this.floor= floor;
    }

    public void setCapacity( int capacity){
        this.capacity = capacity;
    }

    public void setType( String type){
        this.type= type;
    }

    public void setDescription(String description){
        this.description= description;
    }

    public void setPrice(double price){
        this.price= price;
    }

//    public void setAvaible(){
//        avaible = true;
//    }
//
//    public void setBusy(){
//        avaible = false;
//    }

    public void Reverse(LocalDate startDate, LocalDate finishDate){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        for(LocalDate date=startDate; date.isBefore(finishDate); date=date.plusDays(1)){
            String d = date.format(formatter);
            reversedDates.add(d);
        }
    }

    public boolean isReversed(LocalDate startDate, LocalDate finishDate){
        boolean b = false;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        for(LocalDate date=startDate; date.isBefore(finishDate); date = date.plusDays(1)){
            String d = date.format(formatter);
            if(reversedDates.contains(d)) {
                b = true;
                break;
            }
        }
        return b;
    }

    public void print(){
        System.out.println("id: "+id);
        System.out.println("Floor: "+floor);
        System.out.println("Capacity: "+capacity);
        System.out.println("Type: "+type);
        System.out.println("Description: "+description);
        System.out.println("Price: "+price);

    }


}
