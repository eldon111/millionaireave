package com.emathias.millionaireave

import com.emathias.millionaireave.exceptions.InvalidPropertyException
import grails.transaction.Transactional

@Transactional
class RenterService extends BaseService implements TurnSensitive {

    PropertyService propertyService;

    private static final int TARGET_RENTER_LISTINGS = 3;
    private static final int MAX_LISTING_VARIANCE = 1;
    private static final double REFRESH_CHANCE = 0.7;
    private final Random random = new Random();

    List<RenterListing> getRenterListings(long propertyId) {
        RenterListing.createCriteria().list {
            eq('property.id', propertyId)
        }
    }

    def leaseToRenter(String renterListingId) throws InvalidPropertyException {
        List<Property> properties = propertyService.ownedProperties

        RenterListing renterListing = RenterListing.get(renterListingId);
        List<Renter> renters = Renter.findAllByProperty(renterListing.property);

//		for (Property property : properties) {
//			for (RenterListing renterListing : getRenterListings(property.getId())) {
//				if (renterListing.getId().equals(renterListingId)) {
        if (renters.size() >= renterListing.property.numOfUnits) {
            throw new InvalidPropertyException("This property already has enough renters!");
        }

//		renters.add(renterListing.getRenter());
        renterListing.renter.setProperty(renterListing.property);
        renterListing.renter.save()
        renterListing.delete();

//		renterListing.getProperty().getRenters().add(renterListing.getRenter());
//		renterListing.getProperty().getRenterListings().remove(renterListing);

//		dataAccessService.updateProperties(properties);
//		return;
//				}
//			}
//		}
    }

    private static void replaceRandomRenters(List<RenterListing> renterListings) {
        renterListings.each {
            if (Math.random() < REFRESH_CHANCE) {
                it.renter.properties = generateRandomRenterProperties();
            }
        }
    }

    private void ensureTargetRenterCount(List<RenterListing> renterListings, Property property) {
        int variance = random.nextInt(MAX_LISTING_VARIANCE) + 1;
        variance *= (random.nextBoolean() ? -1 : 1);
        int newTarget = TARGET_RENTER_LISTINGS + variance;

        while (renterListings.size() != newTarget) {
            if (renterListings.size() < newTarget) {
                Renter renter = new Renter(generateRandomRenterProperties());
                renterListings.add(new RenterListing(property:property, renter:renter));
            } else {
                renterListings.remove(0);
            }
        }
    }

    private static Map generateRandomRenterProperties() {
        // TODO: real/better random values
        Renter renter = new Renter(name:"Renter Name");
        renter.setMonthlyPayment(200);
        renter.setMonthsLeftOnLease(12);
        return renter.properties;
    }

    /**
     * Randomly replaces some properties, and also may change the number of
     * properties available
     */
    public void refreshRenterListings() {
        propertyService.ownedProperties.each {
            List<RenterListing> renterListings = getRenterListings(it.id);
            replaceRandomRenters(renterListings);
            ensureTargetRenterCount(renterListings, it);
            RenterListing.saveAll(renterListings)
        }
    }

    @Override
    public void newTurn() {
        refreshRenterListings();
    }
}
