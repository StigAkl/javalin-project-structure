import http.handlers.UsersHandler
import io.javalin.Javalin
import io.javalin.apibuilder.ApiBuilder.path
import io.javalin.config.JavalinConfig
import io.javalin.json.JavalinJackson
import result.repository.InMemoryUserRepository
import result.routes.UserRoutes

fun create(config: JavalinConfig) {
    val userHandler = UsersHandler(InMemoryUserRepository())
    config.jsonMapper(JavalinJackson())
    config.router.apiBuilder {
        path("api") {
            path("v1") {
                path("users", UserRoutes.register())
            }
        }
    }
}

fun main(args: Array<String>) {
    val app = Javalin.create(::create).start(7000)
}