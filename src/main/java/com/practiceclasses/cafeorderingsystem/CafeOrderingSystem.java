/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.practiceclasses.cafeorderingsystem;

/**
 *
 * @author Moriah Edoc test push 1
 */
public class CafeOrderingSystem {
    public static void main(String[] args) {
        // Create a customer
        Customer customer = new Customer();
        customer.name = "Lina";
        customer.contactNumber = "09171234567";
        customer.placeOrder();

        // Create an order
        Order order = new Order();
        order.orderNumber = 1;
        order.calculateTotal();
        order.printReceipt();

        // Create a payment
        Payment payment = new Payment();
        payment.paymentMethod = "Cash";
        payment.amountReceived = 500;
        payment.processPayment(order.totalAmount);
        payment.displayPaymentInfo();
    }
}
