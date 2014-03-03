package com.emathias.millionaireave

import grails.transaction.Transactional

@Transactional
class LoanService extends BaseService {

    List<Loan> getLoans() {
        Loan.findAllByUser(getUser())
    }

    int getLoanOutgo() {
        int total = 0;
        getLoans().each {
            total -= it.getMonthlyPayment();
        }
        return total;
    }

    int getLoansBalance() {
        int total = 0;
        getLoans().each {
            total -= it.getAmount();
        }
        return total;
    }
}
