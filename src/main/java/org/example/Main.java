package org.example;

import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private static ArrayList<Room> rooms;
    static ArrayList<Guest> guests;
    private static ArrayList<Employee> employees;
    private static ArrayList<Reservation> reservations;

    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
//        System.out.printf("Hello and welcome!");
//
//        for (int i = 1; i <= 5; i++) {
//            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
//            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
//            System.out.println("i = " + i);

//        }


        rooms = new ArrayList<>();
        guests = new ArrayList<>();
        employees = new ArrayList<>();
        reservations = new ArrayList<>();


        int i=0;
        while(i!=17){
            System.out.println("Welcome to Hotel Management System");
            System.out.println("1. Add new room");
            System.out.println("2. Show all rooms");
            System.out.println("3. edit room data");
            System.out.println("4. Add new guest");
            System.out.println("5. show all guest");
            System.out.println("6. Search guest by name");
            System.out.println("7. Edit guest data");
            System.out.println("8. Create new reservation");
            System.out.println("9. show all reservation");
            System.out.println("10. Get reservation by guest name");
            System.out.println("11. Get reservation by id");
            System.out.println("12. Edit reservation");
            System.out.println("13. Pay reservation");
            System.out.println("14. Add new Employee");
            System.out.println("15. Show all employee");
            System.out.println("16. Edit employee");
            System.out.println("17. Quit");



            Scanner scanner = new Scanner(System.in);
            i = scanner.nextInt();
            switch (i){
                case 1:
                    RoomsController.addNewRoom(rooms, scanner);
                    break;
                case 2:
                    RoomsController.showAllRooms(rooms);
                    break;
                case 3:
                    RoomsController.editRooms(rooms,scanner);
                    break;
                case 4:
                    GuestController.addNewGuest(guests,scanner);
                    break;
                case 5:
                    GuestController.showAllGuests(guests);
                    break;
                case 6:
                    GuestController.searchGuestByName(guests,scanner);
                    break;
                case 7:
                    GuestController.editGuest(guests,scanner);
                    break;
                case 8:
                    ReservationController.createNewReservation( guests,rooms, reservations, scanner);
                    break;
                case 9:
                    ReservationController.showAllReservations(reservations,scanner);
                    break;
                case 10:
                    ReservationController.getReservationGuestName(reservations, scanner);
                    break;
                case 11:
                    ReservationController.getReservationGuestNameId(reservations, scanner);
                    break;
                case 12:
                    ReservationController.editReservation(guests,rooms,reservations,scanner );
                    break;
                case 13:
                    ReservationController.payReservation(reservations, scanner);
                    break;
                case 14:
                    EmployeesController.addNewEmployee(employees, scanner);
                    break;
                case 15:
                    EmployeesController.showAllEmployees(employees, scanner);
                    break;
                case 16:
                    EmployeesController.editEmployeeData(employees, scanner);
                    break;
                case 17:
                    scanner.close();
                    break;
            }

        }
    }
}