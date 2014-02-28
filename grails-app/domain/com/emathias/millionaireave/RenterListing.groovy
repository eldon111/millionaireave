package com.emathias.millionaireave

class RenterListing {

    Property property;
    Renter renter;

    static belongsTo = [Property, Renter]

    static constraints = {
    }
}
