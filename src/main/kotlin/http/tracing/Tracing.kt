package http.tracing

import io.javalin.http.Context
import org.slf4j.MDC
import java.util.*

const val TRACE_HEADER = "X-REquest-ID"
const val TRACE_ATTR = "traceId"

fun ensureTraceId(ctx: Context): String {
    val id = ctx.attribute<String>(TRACE_ATTR) ?: ctx.header(TRACE_HEADER) ?: UUID.randomUUID().toString()
    val traceId = UUID.fromString(id)
    val uuidString = traceId.toString()
    ctx.attribute(TRACE_ATTR, uuidString)
    ctx.header(TRACE_HEADER, uuidString)
    MDC.put(TRACE_ATTR, uuidString)
    return id
}

