package result.repository

import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.atomic.AtomicInteger
import result.models.User

class InMemoryUserRepository : UserRepository {
  var idSeq = AtomicInteger(2)
  private val users =
          ConcurrentHashMap(
                  mutableMapOf(
                          1 to User(1, "Alice", "alice@test.com"),
                          2 to User(2, "Bob", "bob@test.com")
                  )
          )

  override fun getUserById(id: Int): User? {
    return users[id]
  }

  override fun createUser(name: String, email: String): User {
    val id = idSeq.incrementAndGet()
    val user = User(id, name, email)
    users[id] = user
    return user
  }

  override fun updateUser(id: Int, name: String?, email: String?): User? {
    val existingUser = users[id] ?: return null
    val updatedUser = User(id, name ?: existingUser.name, email ?: existingUser.email)
    users[id] = updatedUser
    return updatedUser
  }

  override fun deleteUser(id: Int): Boolean {
    return users.remove(id) != null
  }

  override fun getAllUsers(): List<User> {
    return users.values.toList()
  }
}
