package com.emathias.millionaireave

import grails.transaction.Transactional

@Transactional
class PropertyService extends BaseService {

    public List<Property> getOwnedProperties() {
        Property.findAllByUser(getUser())
    }

    public Property getOwnedProperty(long propertyId) {
        getOwnedProperties().each {
            if (it.getId() == propertyId) {
                return it
            }
        }
        return null
    }

    public List<Renter> getRenters() {
        Renter.findAllByPropertyInList(ownedProperties)
    }

    public List<Renter> getRentersInProperty(long propertyId) {
        Renter.createCriteria().list {
            eq('property.id', propertyId)
        }
    }

    public int getRentalIncome() {
        int total = 0
        getRenters().each {
            total += it.getMonthlyPayment()
        }
        total
    }

    public int getNumOfRenters() {
        return getRenters().size()
    }

    public int getMaxNumOfRenters() {
        int total = 0
        getOwnedProperties().each {
            total += it.getNumOfUnits()
        }
        total
    }

    public int getNumOfProperties() {
        return getOwnedProperties().size()
    }
}
