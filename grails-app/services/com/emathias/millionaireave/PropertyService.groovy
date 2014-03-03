package com.emathias.millionaireave

import grails.transaction.Transactional
import org.apache.commons.lang.RandomStringUtils
import org.apache.commons.lang.math.RandomUtils

@Transactional
class PropertyService extends BaseService implements TurnSensitive {

	double REFRESH_CHANCE = 0.3
	int MAX_LISTING_VARIANCE = 1
	int TARGET_PROPERTY_LISTINGS = 8

	Random random = new Random()

    public List<MyProperty> getOwnedProperties() {
        MyProperty.findAllByUser(user)
    }

    public MyProperty getOwnedProperty(long propertyId) {
        ownedProperties.each {
            if (it.id == propertyId) {
                return it
            }
        }
        return null
    }

	public List<MyProperty> getAvailableProperties() {
		realtyListings.collect { it.myProperty };
	}

	public List<RealtyListing> getRealtyListings() {
		RealtyListing.findAllByUser(user)
	}

	void refreshAvailableProperties() {
		List<RealtyListing> realtyListings = realtyListings;
		replaceRandomProperties(realtyListings);
		ensureTargetPropertyCount(realtyListings);
		RealtyListing.saveAll(realtyListings)
	}

	void ensureTargetPropertyCount(List<RealtyListing> realtyListings) {
		int variance = random.nextInt(MAX_LISTING_VARIANCE) + 1;
		variance *= (random.nextBoolean() ? -1 : 1);
		int newTarget = TARGET_PROPERTY_LISTINGS + variance;

		while (realtyListings.size() != newTarget) {
			if (realtyListings.size() < newTarget) {
				MyProperty property = generateRandomMyPropertyProperties()
				RealtyListing realtyListing = new RealtyListing(myProperty: property, user: getUser())
				realtyListings.add(realtyListing);
			} else {
				realtyListings.remove(0).delete();
			}
		}
	}

	void replaceRandomProperties(List<RealtyListing> realtyListings) {
		realtyListings.each {
			if (Math.random() < REFRESH_CHANCE) {
				it.myProperty.properties = generateRandomMyPropertyProperties();
				it.save()
			}
		}
	}

	private MyProperty generateRandomMyPropertyProperties() {
		MyProperty property = new MyProperty()
		property.name = RandomStringUtils.randomAscii(10)
		property.numOfUnits = RandomUtils.nextInt(4) + 1
		property.propertyType = PropertyType.RESIDENTIAL
		property.quality = Quality.STANDARD
		property.value = 100
		property.user = getUser()
		property.save()
		return property
	}

	public List<Renter> getRenters() {
        Renter.findAllByMyPropertyInList(ownedProperties)
    }

    public List<Renter> getRentersInProperty(MyProperty myProperty) {
		Renter.findAllByMyProperty(myProperty)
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

	@Override
	void newTurn() {
		refreshAvailableProperties()
	}
}
