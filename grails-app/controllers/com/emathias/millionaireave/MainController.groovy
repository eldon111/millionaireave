package com.emathias.millionaireave

class MainController {

    PropertyService propertyService
    LoanService loanService
    BillService billService
    JobService jobService

    def index() {
        def model = [:]

        // building info
        model['rentalIncome'] = propertyService.rentalIncome
        model['numOfProperties'] = propertyService.numOfProperties
        model['numOfRenters'] = propertyService.numOfRenters
        model['maxNumOfRenters'] = propertyService.maxNumOfRenters

        // loan info
        model['loanOutgo'] = loanService.loanOutgo
        model['loanBalance'] = loanService.loanBalance

        // bill info
        model['billOutgo'] = billService.billOutgo

        // job info
        model['jobIncome'] = jobService.jobIncome
        model['jobSummaries'] = jobService.jobSummaries

        return model
    }
}
