/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practiceclasses.cafeorderingsystem;

/**
 *
 * @author Moriah Edoc
 */
public class Order {
    int orderNumber;
    double totalAmount;

    public void calculateTotal() {
        totalAmount = 200.00; // temporary value for demonstration
    }

    public void printReceipt() {
        System.out.println("Order #" + orderNumber + " - Total: ₱" + totalAmount);
    }    
}
