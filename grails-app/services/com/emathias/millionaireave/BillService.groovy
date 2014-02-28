package com.emathias.millionaireave

import grails.transaction.Transactional

@Transactional
class BillService extends BaseService {

    List<Bill> getBills() {
        Bill.findAllByUser(getUser())
    }

    int getBillOutgo() {
        int total = 0;
        getBills().each {
            total += it.getMonthlyPayment();
        }
        return total;
    }
}
