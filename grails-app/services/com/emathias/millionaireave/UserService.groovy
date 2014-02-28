package com.emathias.millionaireave

import grails.transaction.Transactional

@Transactional
class UserService extends BaseService implements TurnSensitive {

    JobService jobService
    PropertyService propertyService
    BillService billService
    LoanService loanService

    String getPlayerFullName() {
        return " ${user.firstname} ${user.lastname}";
//        return String.format("%s %s", user.firstname, user.lastname);
    }

    public int getCash() {
        return user.cash;
    }

    public int getMonthlyCashflow() {
        return monthlyIncome - monthlyOutgo
    }

    public int getMonthlyIncome() {
        return jobService.jobIncome + propertyService.rentalIncome;
    }

    public int getMonthlyOutgo() {
        return billService.billOutgo + loanService.loanOutgo;
    }

    public String getAgeString() {
        int age = user.age;
        int years = age / 12;
        int months = age - (years * 12);
        return "${years}y ${months}m"
    }

    @Override
    public void newTurn() {
        User u = user;
        u.turn++;
        u.cash += monthlyCashflow;
    }
}
