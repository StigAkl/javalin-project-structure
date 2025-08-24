package http.handlers

import io.javalin.http.Context
import result.models.User
import result.repository.UserRepository

class UsersHandler(val repository: UserRepository) {
    fun listUsers(ctx: Context): List<User> {
        val allUsers = repository.getAllUsers()
        return allUsers
    }
}