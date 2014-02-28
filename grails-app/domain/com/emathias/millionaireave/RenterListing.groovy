package com.emathias.millionaireave

class RenterListing {

    Building building;
    Renter renter;

    static belongsTo = [Building, Renter]

    static constraints = {
    }
}
