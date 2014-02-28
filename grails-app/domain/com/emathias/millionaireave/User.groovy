package com.emathias.millionaireave

class User {

    String username;
    String firstname;
    String lastname;
    String nickname;
    boolean accountExpired;
    boolean accountLocked;
    boolean credentialsExpired;
    boolean enabled;
    int cash;
    int turn;

    // starting age in months
    static final int STARTING_AGE = (25 * 12);

    static hasMany = [roles: Role]

    static transients = ['STARTING_AGE']

    static constraints = {
        nickname nullable: true
    }
}
