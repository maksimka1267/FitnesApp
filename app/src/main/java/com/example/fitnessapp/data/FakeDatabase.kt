package com.example.fitnessapp.data

import com.example.fitnessapp.model.User

object FakeDatabase {
    var users = mutableListOf<User>()

    fun register(user: User) {
        users.add(user)
    }

    fun login(email: String, password: String): Boolean {
        return users.any { it.email == email && it.password == password }
    }
}