package com.emathias.millionaireave

class BankListing {

    User user
    Building property
    static belongsTo = [Building, User];

    static constraints = {
        property unique: true
    }
}
