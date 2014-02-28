package com.emathias.millionaireave

class Renter {

    Building building;
    String name;
    Integer monthlyPayment;
    Integer monthsLeftOnLease;
    Float reliability;

    static belongsTo = [Building]

    static constraints = {
		building nullable: true
    }
}
