package result.models

data class Dataset(val id: Int, val name: String, val description: String, val ownerUserId: Int)

data class CreateDatasetRequest(val name: String, val description: String, val ownerUserId: Int)

data class UpdateDatasetRequest(val name: String?, val description: String?, val ownerUserId: Int?)
