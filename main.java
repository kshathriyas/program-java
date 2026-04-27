
public class main {
    public static void main(String[] args) {

        System.out.println("----- Single Inheritance -----");
        Car c = new Car();
        c.start();
        c.drive();

        System.out.println("\n----- Multilevel Inheritance -----");
        Manager m = new Manager();
        m.showName();
        m.work();
        m.manage();

        System.out.println("\n----- Hybrid Inheritance -----");
        Monitor mon = new Monitor();
        mon.schoolName();
        mon.study();
        mon.play();
        mon.responsibility();
    }
}



class Vehicle {
    void start() {
        System.out.println("Vehicle starts");
    }
}

class Car extends Vehicle {
    void drive() {
        System.out.println("Car is driving");
    }
}



class Bike extends Vehicle{
    void ride() {
        System.out.println("Bike is riding");
    }
   
    }


class Employee extends Person {
    void work() {
        System.out.println("Employee is working");
    }
}

class Manager extends Employee {
    void manage() {
        System.out.println("Manager is managing");
    }
}


class School {
    void schoolName() {
        System.out.println("ABC School");
    }
}

interface Sports {
    void play();
}

class Student extends School implements Sports {
    public void play() {
        System.out.println("Student plays sports");
    }

    void study() {
        System.out.println("Student studies");
    }
}

class Monitor extends Student {
    void responsibility() {
        System.out.println("Monitor manages class");
    }
} 
    

