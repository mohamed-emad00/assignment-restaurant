package com.line;

import com.line.menu.DishCategory;
import com.line.menu.Menu;
import com.line.table.Table;

import java.util.Scanner;

public class Main {

    static void printMenu(){
        System.out.println("1. Add dish");
        System.out.println("2. show menu");
        System.out.println("3. update price");
        System.out.println("4. Remove dish");
        System.out.println("5. Open table");
        System.out.println("6. Add dish to table");
        System.out.println("7. Remove Dish from table");
        System.out.println("8. View table");
        System.out.println("9. Close & pay");
        System.out.println("10. Register customer");
        System.out.println("11. Customer lookup");
        System.out.println("12. Best sellers");
        System.out.println("13. Menu by category");
        System.out.println("14. Today's orders");
        System.out.println("0. Exit");
    }
    static void printDishCategory(){
        System.out.println("1. Main");
        System.out.println("2. Dessert");
        System.out.println("3. Drink");
    }
    static void loadMenuData(final Menu menu){
        menu.addDish("K01","Koshary (Large)",75, DishCategory.MAIN);
        menu.addDish("H01","Hawawshi",90,DishCategory.MAIN);
        menu.addDish("F01","Fetta with Meat",140,DishCategory.MAIN);
        menu.addDish("M01","Molokhia with Rice",110,DishCategory.MAIN);
        menu.addDish("D01","Roz bel Laban",45,DishCategory.DESSERT);
        menu.addDish("D02","Om Ali",60,DishCategory.DESSERT);
        menu.addDish("B01","Sugarcane Juice",30,DishCategory.DRINK);
        menu.addDish("B02","Mint Tea",15,DishCategory.DRINK);
    }
    static Table getTable(Table[] tables , int index){
        if(index < 0 || index > 19){
            throw new IllegalArgumentException("invalid table number\nmust be between 0 to 19");
        }
        if(tables[index] == null){
            tables[index] = new Table(index);
        }else{
            tables[index].reOpen();
        }
        return tables[index];
    }

    static void main() {
        int option = 0;
        try {
            final Scanner scan = new Scanner(System.in);
            final Menu menu = new Menu();
            final Table[] tables = new Table[20];
            loadMenuData(menu);
            do {
                try {
                    printMenu();
                    System.out.print("choose the option: ");
                    option = scan.nextInt();
                    scan.nextLine();
                    switch (option) {
                        case 1 -> {
                            System.out.println("--------- Enter the dish info---------");
                            System.out.print("Enter the dish code: ");
                            final String dishCode = scan.nextLine();
                            System.out.print("Enter the dish name: ");
                            final String dishName = scan.nextLine();
                            System.out.print("Enter the dish price: ");
                            final double dishPrice = scan.nextDouble();
                            scan.nextLine();
                            printDishCategory();
                            System.out.print("Choose the dish category ( default is Main ) : ");
                            final byte dishOption = scan.nextByte();
                            scan.nextLine();
                            DishCategory dishCategory;
                            switch (dishOption) {
                                case 1 -> dishCategory = DishCategory.MAIN;
                                case 2 -> dishCategory = DishCategory.DESSERT;
                                case 3 -> dishCategory = DishCategory.DRINK;
                                default -> dishCategory = DishCategory.MAIN;
                            }
                            menu.addDish(dishCode, dishName, dishPrice, dishCategory);
                        }
                        case 2 -> menu.printAllDishes();
                        case 3 -> {
                            System.out.println("------ update dish price ------");
                            System.out.print("Enter the dish code to update its price: ");
                            final String dishCode = scan.nextLine();
                            System.out.print("Enter the new Price: ");
                            final double newPrice = scan.nextDouble();
                            scan.nextLine();
                            if (menu.updatePrice(dishCode, newPrice)) {
                                System.out.println("the dish price updated successfully");
                            }
                        }
                        case 4 -> {
                            System.out.print("Enter the dish code to remove it: ");
                            final String dishCode = scan.nextLine();
                            menu.removeDish(dishCode);
                        }
                        case 5 -> {
                            System.out.print("Enter the table number: ");
                            final int noTable = scan.nextInt();
                            scan.nextLine();
                            getTable(tables,noTable);
                        }
                        case 6 -> {
                            System.out.print("Enter the table number: ");
                            final int noTable = scan.nextInt();
                            scan.nextLine();
                            Table table = getTable(tables,noTable);
                            String dishCode;
                            do{
                                System.out.print("Enter the dish code: ");
                                dishCode = scan.nextLine();
                                table.addDish(menu.getDish(dishCode));
                            }while (!dishCode.equals("0"));
                        }
                        case 7 -> {
                            System.out.print("Enter the table number: ");
                            final int noTable = scan.nextInt();
                            scan.nextLine();
                            Table table = getTable(tables,noTable);
                            System.out.print("Enter the dish code : ");
                            final String dishCode = scan.nextLine();
                            System.out.println( "total: " + table.removeDish(dishCode));
                        }
                        case 8 -> {
                            System.out.print("Enter the table number: ");
                            final int noTable = scan.nextInt();
                            scan.nextLine();
                            Table table = getTable(tables,noTable);
                            table.viewTable();
                        }
                        case 9 -> {
                            System.out.print("Enter the table number: ");
                            final int noTable = scan.nextInt();
                            scan.nextLine();
                            Table table = getTable(tables,noTable);
                            double total = table.closeAndPay();
                            System.out.println("Paid " + total +" EGP. Table " + noTable + " is now free");

                        }
                        case 10 -> {



                        }

                        case 0 -> System.out.println("GoodBye :)");
                        default -> System.out.println("Invalid option ( 0 - 14 ) ");

                    }
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }
            } while (option != 0);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

}
