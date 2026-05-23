package org.example;

import java.util.ArrayList;
import java.util.Scanner;

//import static org.example.Main.rooms;

public class RoomsController {

    public static void addNewRoom(ArrayList<Room> rooms, Scanner scanner){
            System.out.println("Enter floor (int): ");
            int floor = scanner.nextInt();
            System.out.println("Enter Capacity(int): ");
            int capacity = scanner.nextInt();
            System.out.println("Enter type (String): ");
            String type = scanner.next();
            System.out.println("Enter Description (String): ");
            String description = scanner.next();
            System.out.println("Enter Price (Double): ");
            double price = scanner.nextDouble();
            int id = 1000+ rooms.size();
            Room room = new Room(id, floor,capacity, type, description,price);
            rooms.add(room);
            System.out.println("Room added successfully!");
            System.out.println();
    }

    public static void showAllRooms(ArrayList<Room> rooms){
        for(Room room: rooms){
            System.out.println("------------");
            room.print();
            System.out.println("------------");
            System.out.println();
//            System.out.println("------------");
        }
    }

    public static void editRooms(ArrayList<Room> rooms, Scanner scanner){
        System.out.println("Enter room id: \n-1 to show all rooms");
        int i = scanner.nextInt();
        int id ;
        if(i == -1){
            showAllRooms(rooms);
            System.out.println("Enter room id: ");
            int j = scanner.nextInt();
            id = j;
        }else{
            id = i;
        }
        Room room = RoomsController.getRoomById(id,rooms);
        System.out.println("Enter floor: \n-1 to keep it");
        int floor = scanner.nextInt();
        if(floor ==-1) floor= room.getFloor();

        System.out.println("Enter capacity (int): \n-1 to keep it");

        int capacity = scanner.nextInt();
        if(capacity ==-1) capacity = room.getCapacity();

        System.out.println("Enter room type (int): \n-1 to keep it");
        String  type = scanner.next();
        if(type.equals("-1")) type = room.getType();

        System.out.println("Enter room description (String): \n-1 to keep it");
        String description = scanner.next();
        if(description.equals("-1")) description = room.getDescription();
        System.out.println("Enter room price (double): \n-1 to keep it");
        double price = scanner.nextDouble();
        if(price ==-1) price = room.getPrice();

        room.setFloor(floor);
        room.setCapacity(capacity);
        room.setType(type);
        room.setDescription(description);
        room.setPrice(price);

        for(Room r: rooms){
            if( r.getId()== id){
                r = room;
                break;
            }
        }

    }

    public static Room getRoomById(int id, ArrayList<Room> rooms){
        Room room = new Room();
        for(Room r: rooms){
            if(r.getId()== id){
                room = r;
                break;
            }
        }

        return room;
    }


}
