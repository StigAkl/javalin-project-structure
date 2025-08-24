package http.dsl

import http.tracing.ensureTraceId
import io.javalin.http.Context
import io.javalin.http.Handler

typealias ApiHandler<T> = (Context) -> T

data class ApiResponse<T>(
    val data: T,
    val traceId: String
)

fun <T> wrap(handler: ApiHandler<T>) = Handler { ctx ->
    val traceId = ensureTraceId(ctx)
    val data = handler(ctx)
    ctx.json(ApiResponse(data = data, traceId = traceId))
}