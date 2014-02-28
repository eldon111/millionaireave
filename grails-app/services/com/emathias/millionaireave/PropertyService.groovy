package com.emathias.millionaireave

import grails.transaction.Transactional

@Transactional
class PropertyService extends BaseService {

    public List<Building> getOwnedProperties() {
        Building.findAllByUser(user)
    }

    public Building getOwnedProperty(long propertyId) {
        ownedProperties.each {
            if (it.id == propertyId) {
                return it
            }
        }
        return null
    }

    public List<Renter> getRenters() {
        Renter.findAllByBuildingInList(ownedProperties)
    }

    public List<Renter> getRentersInProperty(long propertyId) {
        Renter.createCriteria().list {
            eq('building.id', propertyId)
        }
    }

    public int getRentalIncome() {
        int total = 0
        renters.each {
            total += it.monthlyPayment
        }
        total
    }

    public int getNumOfRenters() {
        return renters.size()
    }

    public int getMaxNumOfRenters() {
        int total = 0
        ownedProperties.each {
            total += it.numOfUnits
        }
        total
    }

    public int getNumOfProperties() {
        return ownedProperties.size()
    }
}
