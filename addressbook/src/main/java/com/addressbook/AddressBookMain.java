package com.addressbook;

public class AddressBookMain {

    public static void main(String[] args) {

        System.out.println("Welcome to Address Book Program");

        Contact contact = new Contact();

        contact.firstName = "Yashraj";
        contact.lastName = "Chouhan";
        contact.address = "Bhopal";
        contact.city = "Bhopal";
        contact.state = "MP";
        contact.zip = "462001";
        contact.phoneNumber = "9876543210";
        contact.email = "yashraj@gmail.com";

        contact.displayContact();
    }
}