package org.example;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class Reservation {

    private LocalDate arrivalDate;
    private LocalDate departureDate;
    private double price;
    private String status;
    private Guest guest;
    private Room room;
    private DateTimeFormatter formatter= DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public Reservation( LocalDate arrivalDate, LocalDate departureDate,double price, String status, Guest guest, Room room){
        this.arrivalDate = arrivalDate;
        this.departureDate = departureDate;
        this.price= price;
        this.status= status;
        this.guest= guest;
        this.room= room;
    }
    public Reservation(){}

    public LocalDate getArrivalDate(){
        return arrivalDate;
    }

    public String getArrivalDatetoString(){
        return arrivalDate.format(formatter);
    }

    public LocalDate getDepartureDate(){
        return departureDate;
    }

    public String getDepartureDateString(){
        return departureDate.format(formatter);
    }

    public String getStatus(){
        return status;
    }

    public Guest getGuest(){
        return guest;
    }

    public Room getRoom(){
        return room;
    }

    public double getPrice() {
        return price;
    }

    public void setArrivalDate(LocalDate arrivalDate){
        this.arrivalDate= arrivalDate;
    }

    public void setDepartureDate(LocalDate departureDate){
        this.departureDate = departureDate;
    }

    public void setPrice(double price){
        this.price = price;
    }

    public void setStatus(String Status){
        this.status= status;
    }

    public void setGuest( Guest guest){
        this.guest= guest;
    }

    public void setRoom( Room room){
        this.room= room;
    }

    public void print(){
        System.out.println("\n****************");
        System.out.println("Arrival Date: " +arrivalDate.format(formatter) );
//        System.out.println(" Date: " +arrivalDate.format(formatter) );
        System.out.println("Departure Date: " +departureDate.format(formatter) );

        int days = Period.between(arrivalDate, departureDate).getDays();
        System.out.println(days+"Days");
//        System.out.println(Period.between(arrivalDate, departureDate).getDays() + "Days");
        System.out.println("******** Guest information's ********");
        guest.print();
        System.out.println("******** Room information's ********");
        room.print();
        System.out.println("******** Total ********");
        double price = days*room.getPrice();
        System.out.println("Price: "+price);
        System.out.println("Total after discount: "+ this.price);
        System.out.println("****************\n");

    }
}
