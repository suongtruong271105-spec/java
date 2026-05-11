/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bai9;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author admin
 */
class Bill {
    private String billCode; 
    private String customerName;
    private String createdDate; 
    private float discount;
    private double totalPrice;

    public Bill() {}

    public String getBillCode() {
        return billCode;
    }

    public void setBillCode(String billCode) {
        this.billCode = billCode;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    public float getDiscount() {
        return discount;
    }

    public void setDiscount(float discount) {
        this.discount = discount;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    @Override
    public String toString() {
        return "Bill{" +
                "billCode='" + billCode + '\'' +
                ", customerName='" + customerName + '\'' +
                ", createdDate='" + createdDate + '\'' +
                ", discount=" + discount +
                ", totalPrice=" + totalPrice +
                '}';
    }
}

class Item {
    private String billCode;
    private String productName;
    private int quantity;
    private double price;

    public Item() {}

    public String getBillCode() {
        return billCode;
    }

    public void setBillCode(String billCode) {
        this.billCode = billCode;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Item{" +
                "billCode='" + billCode + '\'' +
                ", productName='" + productName + '\'' +
                ", quantity=" + quantity +
                ", price=" + price +
                '}';
    }
}

class SalesSystem {
    private final List<Bill> bills = new ArrayList<>();
    private final List<Item> items = new ArrayList<>();

    public boolean saveBill(Bill bill) {
        bills.add(bill);
        return true; 
    }

    public boolean addItems(final List<Item> newItems) {
        items.addAll(newItems);
        return true; 
    }

    public List<Bill> getAll() {
        Collections.sort(bills, Comparator.comparing(Bill::getCreatedDate));
        return bills;
    }

    public List<Bill> findBillsByCustomerName(final String customerName) {
        List<Bill> customerBills = new ArrayList<>();
        for (Bill bill : bills) {
            if (bill.getCustomerName().equalsIgnoreCase(customerName)) {
                customerBills.add(bill);
            }
        }
        Collections.sort(customerBills, Comparator.comparing(Bill::getCreatedDate));
        return customerBills;
    }

    public List<Item> findItemsByBillCode(final String billCode) {
        List<Item> billItems = new ArrayList<>();
        for (Item item : items) {
            if (item.getBillCode().equals(billCode)) {
                billItems.add(item);
            }
        }
        Collections.sort(billItems, Comparator.comparing(Item::getProductName));
        return billItems;
    }

    public boolean deleteItems(final List<Item> itemsToDelete) {
        items.removeAll(itemsToDelete);
        return true; 
    }
}

public class Bai9{
    private static final SalesSystem salesSystem = new SalesSystem();

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int choice;
            
            do {
                System.out.println("--- Menu ---");
                System.out.println("1. Create new bill");
                System.out.println("2. Add one or more item(s) into a specific bill");
                System.out.println("3. Delete one or more item(s) from a bill");
                System.out.println("4. Display all bills, sorted by created date");
                System.out.println("5. Display customer's bills, sorted by created date");
                System.out.println("6. Display item(s) from a specific bill");
                System.out.println("7. Exit");
                System.out.print("Enter your choice: ");
                choice = scanner.nextInt();
                scanner.nextLine(); 
                
                switch (choice) {
                    case 1 -> createNewBill(scanner);
                    case 2 -> addItemsToBill(scanner);
                    case 3 -> deleteItemsFromBill(scanner);
                    case 4 -> displayAllBills();
                    case 5 -> displayCustomerBills(scanner);
                    case 6 -> displayItemsFromBill(scanner);
                    case 7 -> System.out.println("Exiting...");
                    default -> System.out.println("Invalid choice! Please try again.");
                }
            } while (choice != 7);
        }
    }

    private static void createNewBill(Scanner scanner) {
        Bill bill = new Bill();
        System.out.print("Enter bill code (e.g., B0001): ");
        bill.setBillCode(scanner.nextLine());
        System.out.print("Enter customer name: ");
        bill.setCustomerName(scanner.nextLine());
        System.out.print("Enter created date (YYYY-MM-DD): ");
        bill.setCreatedDate(scanner.nextLine());
        System.out.print("Enter discount: ");
        bill.setDiscount(scanner.nextFloat());
        System.out.print("Enter total price: ");
        bill.setTotalPrice(scanner.nextDouble());
        salesSystem.saveBill(bill);
        System.out.println("Bill created successfully!");
    }

    private static void addItemsToBill(Scanner scanner) {
        System.out.print("Enter bill code to add items: ");
        String billCode = scanner.nextLine();
        List<Item> newItems = new ArrayList<>();
        
        String moreItems;
        do {
            Item item = new Item();
            item.setBillCode(billCode);
            System.out.print("Enter product name: ");
            item.setProductName(scanner.nextLine());
            System.out.print("Enter quantity: ");
            item.setQuantity(scanner.nextInt());
            System.out.print("Enter price: ");
            item.setPrice(scanner.nextDouble());
            newItems.add(item);
            
            System.out.print("Add another item? (yes/no): ");
            moreItems = scanner.next();
            scanner.nextLine(); 
        } while (moreItems.equalsIgnoreCase("yes"));

        salesSystem.addItems(newItems);
        System.out.println("Items added successfully!");
    }

    private static void deleteItemsFromBill(Scanner scanner) {
        System.out.print("Enter bill code to delete items: ");
        String billCode = scanner.nextLine();
        List<Item> itemsToDelete = new ArrayList<>();

        String moreItems;
        do {
            Item item = new Item();
            item.setBillCode(billCode);
            System.out.print("Enter product name to delete: ");
            item.setProductName(scanner.nextLine());
            System.out.print("Enter quantity to delete: ");
            item.setQuantity(scanner.nextInt());
            itemsToDelete.add(item);
            
            System.out.print("Delete another item? (yes/no): ");
            moreItems = scanner.next();
            scanner.nextLine(); 
        } while (moreItems.equalsIgnoreCase("yes"));

        salesSystem.deleteItems(itemsToDelete);
        System.out.println("Items deleted successfully!");
    }

    private static void displayAllBills() {
        List<Bill> bills = salesSystem.getAll();
        for (Bill bill : bills) {
            System.out.println(bill);
        }
    }

    private static void displayCustomerBills(Scanner scanner) {
        System.out.print("Enter customer name: ");
        String customerName = scanner.nextLine();
        List<Bill> bills = salesSystem.findBillsByCustomerName(customerName);
        for (Bill bill : bills) {
            System.out.println(bill);
        }
    }

    private static void displayItemsFromBill(Scanner scanner) {
        System.out.print("Enter bill code: ");
        String billCode = scanner.nextLine();
        List<Item> items = salesSystem.findItemsByBillCode(billCode);
        for (Item item : items) {
            System.out.println(item);
        }
    }
}


