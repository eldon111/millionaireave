package com.emathias.millionaireave

class Role {

    String role;

    static hasMany = [users:User]
    static belongsTo = [User]

    static constraints = {
    }
}
