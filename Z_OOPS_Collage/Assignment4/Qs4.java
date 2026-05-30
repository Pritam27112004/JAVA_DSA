// 4) Create a class “Person” with fields “name” and “age” and a
// method “display()” that prints the name and age of the person.
// Create a subclass “Employee” that extends “Person” and adds a
// field “salary” and a method “display()” that prints the name, age,
// and salary of the employee.
// Create an object of the “Person” class and call the “display()”
// method.
// Create an object of the `Employee` class and call the “display()”
// method.
class Person{
    String name;
    int age;
    public Person(String name,int age){
        this.name = name;
        this.age = age;
    }
    void display(){
        System.out.println(this.name + " " + this.age);
    }
}
class Employee extends Person{
    int salary;
    public Employee(String name,int age,int salary){
        super(name,age);
        this.salary = salary;
    }
    void display(){
        System.out.println("name " +this.name + " age : " + this.age+" salary : " + this.salary);
    }
}
class Qs4{
    public static void main(String args[]){
         Person pp = new Person("pritam",20);
         pp.display();
         Employee mm = new Employee("Raj",32,90000);
         mm.display();
// pritam 20
// name Raj age : 32 salary : 90000
    }
}