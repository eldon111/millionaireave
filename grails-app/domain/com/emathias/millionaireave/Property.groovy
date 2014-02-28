package com.emathias.millionaireave

import com.emathias.millionaireave.Quality

class Property {

    User user;
    Loan mortgage;
    String name;
    Integer numOfUnits;
    Integer value;
    Quality quality;
    PropertyType propertyType;

    static belongsTo = [User]

    static constraints = {
        mortgage nullable: true
    }

    public int getRentalIncome() {
//		int total = 0;
//		for (Renter renter : renters) {
//			total += renter.getMonthlyPayment();
//		}
//		return total;
        return 0;
    }

    int getTotalIncome() {
        rentalIncome - mortgagePayment
//        if (mortgage != null) {
//            return rentalIncome - mortgage.monthlyPayment;
//        } else {
//            return rentalIncome;
//        }
    }

    int getMortgagePayment() {
        mortgage?.monthlyPayment
//        if (getMortgage() != null) {
//            return getMortgage().getMonthlyPayment();
//        } else {
//            return 0;
//        }
    }
}
