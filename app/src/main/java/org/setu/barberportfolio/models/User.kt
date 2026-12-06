package org.setu.barberportfolio.models

data class User(
    var id: Long = 0L,
    var email: String = "",
    var salt: String = "",
    var passwordHash: String = ""
)