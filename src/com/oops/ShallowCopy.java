package com.oops;

class Address {
    String city;

    public Address(String city) {
        this.city = city;
    }
}

class Emp implements Cloneable {

    int Eid;
    String Ename;
    double Esalary;
    Address address;

    public Emp(int eid, String ename, double esalary, Address address) {
        Eid = eid;
        Ename = ename;
        Esalary = esalary;
        this.address = address;
    }

//    // Shallow Copy Constructor
//    public Emp(Emp e) {
//        this.Eid = e.Eid;
//        this.Ename = e.Ename;
//        this.Esalary = e.Esalary;
//
//        // same reference copied
//        this.address = e.address;
//    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone(); // shallow copy
    }
}

public class ShallowCopy {

    public static void main(String[] args) throws CloneNotSupportedException {

        Address add = new Address("hyd");

        Emp e1 = new Emp(1, "sanjay", 100000, add);

        Emp e2 = (Emp) e1.clone();

        System.out.println("Before Modification");
        System.out.println("e1 city = " + e1.address.city);
        System.out.println("e2 city = " + e2.address.city);

        // Modify through copied object
        e2.address.city = "Delhi";

        System.out.println("After Modification");
        System.out.println("e1 city = " + e1.address.city);
        System.out.println("e2 city = " + e2.address.city);

        System.out.println("Address Reference Check");
        System.out.println(e1.address == e2.address);
    }
}
