package com.emathias.millionaireave

import grails.transaction.Transactional

@Transactional
class LoanService extends BaseService {

    List<Loan> getLoans() {
        Loan.findAllByUser(user)
    }

    int getLoanOutgo() {
        int total = 0;
        loans.each {
            total -= it.getMonthlyPayment();
        }
        return total;
    }

    int getLoansBalance() {
        int total = 0;
        loans.each {
            total -= it.balance;
        }
        return total;
    }

    void applyForLoan(int amount) {
        Loan loan = new Loan(
                user: user,
                name: "bank loan",
                balance: amount,
                downPayment: 0,
                monthlyPayment: amount / 10,
                loanType: LoanType.BANK_LOAN,
                importance: Importance.STANDARD
        ).save()
    }

    void makeLoanPayment(Loan loan, int amount) {
        if (loan.balance < amount) {
            return
        }
        if (amount <= 0) {
            return
        }
        if (user.cash < amount) {
            return
        }
        loan.balance -= amount
        user.cash -=amount
        loan.save()
        user.save()
    }

    def getLoan(long loanId) {
        Loan.get(loanId)
    }
}
