package week2;

class Person {
    void displayInfo() {
        System.out.println("Name: Alex Johnson, Age: 35");
    }
}

class Employee extends Person {
    void displayRole() {
        System.out.println("Role: Senior Team Lead");
    }
}

class Manager extends Employee {
    void displayDepartment() {
        System.out.println("Department: Software Engineering");
    }
}

public class qns02 {

    public static void main(String[] args) {
        Manager mgr = new Manager();

        mgr.displayInfo();
        mgr.displayRole();
        mgr.displayDepartment();
    }

}