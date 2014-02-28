package com.emathias.millionaireave

class RealtyListing {

    User buyer;
    Property property;
    Integer askingPrice;
    Integer offeredPrice;
    Boolean offerAccepted;

    static belongsTo = [User, Property]

    static constraints = {
    }
}
