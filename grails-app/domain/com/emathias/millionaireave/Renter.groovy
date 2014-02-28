package com.emathias.millionaireave

class Renter {

    Property property;
    String name;
    Integer monthlyPayment;
    Integer monthsLeftOnLease;
    Float reliability;

    static belongsTo = [Property]

    static constraints = {
    }
}
