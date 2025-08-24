package result.repository

import result.models.*

interface UserRepository {
  fun getUserById(id: Int): User?
  fun createUser(name: String, email: String): User
  fun updateUser(id: Int, name: String?, email: String?): User?
  fun deleteUser(id: Int): Boolean
  fun getAllUsers(): List<User>
}
