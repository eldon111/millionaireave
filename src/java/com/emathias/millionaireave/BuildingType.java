package com.emathias.millionaireave;

public enum BuildingType {
    RESIDENTIAL("Residential", ""),
	COMMERCIAL("Commercial", "");

	public final String name;
	public final String description;

	BuildingType(String name, String description) {
		this.name = name;
		this.description = description;
	}
}