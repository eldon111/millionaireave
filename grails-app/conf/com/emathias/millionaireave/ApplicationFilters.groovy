package com.emathias.millionaireave

class ApplicationFilters {

    def filters = {
        all(controller:'*', action:'*') {
            before = {
            }
            after = { Map model ->
                model['playerName'] = "T-Bone"
                model['playerMoney'] = "9999"
                model['playerAge'] = "36y 5m"
                model['playerCashflow'] = "600"
            }
            afterView = { Exception e ->
            }
        }
    }
}
