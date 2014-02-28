package com.emathias.millionaireave

class RealtyListing {

    User buyer;
    Building property;
    Integer askingPrice;
    Integer offeredPrice;
    Boolean offerAccepted;

    static belongsTo = [User, Building]

    static constraints = {
    }
}
