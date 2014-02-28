package com.emathias.millionaireave

class PropertyController {

    PropertyService propertyService
    RenterService renterService

    def list() {
        //TEMP
        new Property(name:'some property',
                user: propertyService.getUser(),
                numOfUnits: 1,
                value: 100,
                quality: Quality.STANDARD,
                propertyType: PropertyType.RESIDENTIAL).save()
        new Property(name:'some property',
                user: propertyService.getUser(),
                numOfUnits: 2,
                value: 2000,
                quality: Quality.PLUSH,
                propertyType: PropertyType.COMMERCIAL).save()

        Property[] ownedProperties = propertyService.ownedProperties
        def rentersByProperty = [:]
        ownedProperties.each {
            rentersByProperty[it.id] = propertyService.getRentersInProperty(it.id)
        }

        return ['properties':ownedProperties, 'rentersByProperty':rentersByProperty]
    }

    def show() {
        return ['property':propertyService.getOwnedProperty(params.long('id'))]
    }

    def renters() {
        // TODO: remove after testing
        renterService.refreshRenterListings();

        long propertyId = params.long('propertyId');
        return ['renterListings':renterService.getRenterListings(propertyId),
                'property':propertyService.getOwnedProperty(propertyId)]
    }

//    @RequestMapping("/leaseto/{renterListingId}")
//    @ResponseBody
//    public SimpleResponse lease(@PathVariable String renterListingId) {
//        try {
//            renterListingService.leaseToRenter(renterListingId);
//            return new SimpleResponse(true, "Property leased");
//        } catch (InvalidPropertyException e) {
//            return new SimpleResponse(false, e.getMessage());
//        }
//    }
}
