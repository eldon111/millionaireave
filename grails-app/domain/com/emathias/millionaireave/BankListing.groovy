package com.emathias.millionaireave

class BankListing {

    User user
    Property property
    static belongsTo = [Property, User];

    static constraints = {
        property unique: true
    }
}
