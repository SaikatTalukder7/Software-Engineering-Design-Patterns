Writing

# Practice Lab

# Task 1: Online Shopping Management System

## Existing Implementation

An e-commerce company currently supports cash and card payments and email notifications. It plans to introduce mobile banking, SMS notifications and different discount policies. Most functionality is concentrated in a single class, making maintenance difficult.

java

```java
class Order {
    public void calculateTotal() {
        System.out.println("Calculating order total");
    }

    public void processPayment(String paymentType) {
        if (paymentType.equals("Cash")) {
            System.out.println("Processing cash payment");
        } else if (paymentType.equals("Card")) {
            System.out.println("Processing card payment");
        }
    }

    public void sendNotification() {
        System.out.println("Sending email notification");
    }

    public void saveOrder() {
        System.out.println("Saving order to database");
    }

    public double calculateDiscount(String customerType, double amount) {
        if (customerType.equals("Regular")) return amount * 0.05;
        if (customerType.equals("Premium")) return amount * 0.10;
        return 0;
    }
}
```

## Requirements

- Separate order calculation, payment, notification and database responsibilities.
- Introduce bKash and Nagad without modifying existing payment-processing logic.
- Introduce new discount policies without modifying the Order class.
- Allow email and SMS notification services to be used interchangeably.
- Ensure high-level order processing depends on abstractions rather than concrete payment and notification classes.
- Online customers can place orders, pay and track deliveries; in-store customers can place orders and pay but do not require tracking.

## Tasks

- Identify the SOLID violations and explain their consequences.
- Refactor the system by applying all five SOLID principles appropriately.
- Demonstrate at least two payment methods, two notification methods and two discount policies.
- Demonstrate that implementations can be substituted without breaking their expected behavioral contracts.

---

# Task 2: Online Food Ordering System

## Project Description

A restaurant wants an extensible online food ordering system. Customers must be able to combine multiple food customizations dynamically. Restaurant staff and customers should receive notifications whenever order status changes. New food items, payment methods and discount policies should require minimal changes to existing classes.

## Feature Requirements

| Feature | Requirements |
| --- | --- |
| Food ordering | Pizza, Burger, Sandwich |
| Customization | Extra cheese, extra meat, extra sauce |
| Payment | Cash, Card, bKash |
| Notification | Email, SMS |
| Order status | Pending, Preparing, Delivered, Cancelled |
| Discount | Regular, Premium, Festival |
| Configuration | One shared application configuration |

## Student Tasks

- Implement the system using SOLID principles and at least three appropriate design patterns.
- Include at least one creational, one structural and one behavioral pattern.
- Justify each pattern selection and avoid unnecessary patterns.

## Sample Output

text

```text
Order ID: 101
Food: Pizza | Base price: Tk. 400
Extra cheese: Tk. 50 | Extra meat: Tk. 100
Subtotal: Tk. 550
Premium discount: Tk. 55
Final amount: Tk. 495
Payment method: bKash | Payment successful.
Order status: Pending
Order status: Preparing | Customer notified through SMS.
Order status: Delivered | Customer notified through SMS.
```
