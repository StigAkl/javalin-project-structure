package result.routes

import http.dsl.wrap
import http.handlers.UsersHandler
import io.javalin.apibuilder.ApiBuilder.*
import io.javalin.apibuilder.EndpointGroup
import result.repository.InMemoryUserRepository

object UserRoutes {
    val userRepository = InMemoryUserRepository()
    val userHandler = UsersHandler(userRepository)

    fun register(): EndpointGroup = EndpointGroup {
        get("/list", wrap(userHandler::listUsers))
    }
}
