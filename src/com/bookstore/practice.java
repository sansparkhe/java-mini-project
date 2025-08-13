package com.bookstore;
// public class practice {
//     public static void main (String args[]){
//         System.out.println("hello world!");
//     }

// }

class Car{
    String color;
    int speed;
    public static void main(String[] args) {
        Car car = new Car();
        car.color = "red";
        car.speed = 120;
        System.out.println("The car is " + car.color + " and is going " + car.speed);
    }
    
}