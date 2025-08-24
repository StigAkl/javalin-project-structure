package result.models

data class Event(
        val id: Int,
        val name: String,
        val startsAt: String,
        val endsAt: String,
        val ownerUserId: Int
)

data class CreateEventRequest(
        val name: String,
        val startsAt: String,
        val endsAt: String,
        val ownerUserId: Int
)

data class UpdateEventRequest(
        val name: String?,
        val startsAt: String?,
        val endsAt: String?,
        val ownerUserId: Int?
)
